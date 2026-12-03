/* FIXME : Proper results, suboptimal code. Rewrite!

time java -Xmx64m Part1.java
1269

________________________________________________________
Executed in  570.56 millis    fish           external
   usr time    1.82 secs      0.00 micros    1.82 secs
   sys time    0.07 secs    646.00 micros    0.07 secs
*/

record Spell(
        String name,
        int cost,
        int timer,
        Consumer<State> fn) {

    Spell tick() {
        return new Spell(name, cost, timer - 1, fn);
    }
}

final Spell[] INSTANTS = {
        new Spell("Magic Missile", 53, 0, state -> {
            state.bossHealth -= 4;
        }),
        new Spell("Drain", 73, 0, state -> {
            state.bossHealth -= 2;
            state.playerHealth += 2;
        }) };

final Spell[] ENCHANTMENTS = {
        new Spell("Shield", 113, 6, state -> {
            state.playerArmor += 7;
        }),
        new Spell("Poison", 173, 6, state -> {
            state.bossHealth -= 3;
        }),
        new Spell("Recharge", 229, 5, state -> {
            state.playerMana += 101;
        }) };

class State {

    enum TurnOf {
        PLAYER, BOSS
    }

    TurnOf currently = State.TurnOf.PLAYER;

    int playerHealth;
    int playerMana;
    int playerArmor = 0;

    int bossHealth;
    int bossDamage;

    State(int playerHealth, int playerMana, int bossHealth, int bossDamage) {
        this.playerHealth = playerHealth;
        this.playerMana = playerMana;

        this.bossHealth = bossHealth;
        this.bossDamage = bossDamage;
    }

    State(State other, int manaLoss) {
        currently = (other.currently == TurnOf.PLAYER) ? TurnOf.BOSS : TurnOf.PLAYER;

        playerHealth = other.playerHealth;
        playerMana = other.playerMana - manaLoss;
        playerArmor = 0;

        bossHealth = other.bossHealth;
        bossDamage = other.bossDamage;
    }

}

// FIXME : Should probably be a part of State, same as this::turn!
Integer lowestManaSpent = null;

Integer turn(List<Spell> effects, State state, int manaSpent) {
    // FIXME : can liveness checks can be combined?
    if (state.playerHealth <= 0) {
        return null;
    }

    // FIXME : effects must be a part of State, I think...
    for (var effect : effects) {
        effect.fn.accept(state);
    }
    effects = effects.stream()
            .map(Spell::tick)
            .filter(x -> x.timer > 0)
            .toList();

    if (state.bossHealth <= 0) {
        return manaSpent;
    }

    // --- //

    if (state.currently == State.TurnOf.BOSS) {
        var bossAttack = Math.max(1, state.bossDamage - state.playerArmor);
        state.playerHealth -= bossAttack;
        // FIXME : Is there more elegant way to chage turns?
        state.currently = State.TurnOf.PLAYER;
        return turn(effects, state, manaSpent);
    }

    // --- //

    for (var instant : INSTANTS) {
        if (instant.cost > state.playerMana) {
            continue;
        }
        if (lowestManaSpent != null && manaSpent + instant.cost >= lowestManaSpent) {
            return lowestManaSpent;
        }
        var newState = new State(state, instant.cost);
        instant.fn.accept(newState);
        var res = turn(effects, newState, manaSpent + instant.cost);
        if (res != null) {
            lowestManaSpent = (lowestManaSpent != null) ? Math.min(lowestManaSpent, res) : res;
        }
    }

    // FIXME : INSTANTS and ENCHANTMENTS are too similar! Combine them... Somehow...
    for (var enchantment : ENCHANTMENTS) {
        var sameEffectActive = effects.stream()
                .anyMatch(x -> x.name.equals(enchantment.name));
        if (enchantment.cost > state.playerMana || sameEffectActive) {
            continue;
        }
        if (lowestManaSpent != null && manaSpent + enchantment.cost >= lowestManaSpent) {
            return lowestManaSpent;
        }
        var newState = new State(state, enchantment.cost);
        var newEffects = new ArrayList<>(effects);
        newEffects.add(enchantment);
        var res = turn(newEffects, newState, manaSpent + enchantment.cost);
        if (res != null) {
            lowestManaSpent = (lowestManaSpent != null) ? Math.min(lowestManaSpent, res) : res;
        }
    }

    return lowestManaSpent;
}

void main() {
    var state = new State(50, 500, 58, 9);
    var minMana = turn(List.of(), state, 0);
    IO.println(minMana);
}
