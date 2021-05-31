import Test.HUnit ((~=?), runTestTT, Testable(test))
import Control.Monad (void)

main :: IO ()
main = void . runTestTT $ test
    [ "DlyPrgrmmr" ~=? removeChars "aeiou " "Daily Programmer"
    ]

removeChars :: String -> String -> String
removeChars toDel = filter (`notElem` toDel)
