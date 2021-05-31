import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))

data LeapYear = Common | Leap
    deriving (Eq, Show)

main :: IO ()
main = void . runTestTT $ test
    [ (20, Leap)   ~=? centuryAndLeapYear 1996
    , (19, Common) ~=? centuryAndLeapYear 1900
    ]

centuryAndLeapYear :: Int -> (Int, LeapYear)
centuryAndLeapYear y = (century, isLeapYear y)
    where century = fullCent + signum yearsInNextCent
          (fullCent, yearsInNextCent) = divMod y 100

isLeapYear :: Int -> LeapYear
isLeapYear y = if y `mod` 4 == 0 && (y `mod` 100 /= 0 || y `mod` 400 == 0)
    then Leap
    else Common
