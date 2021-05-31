import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))

main :: IO ()
main = void . runTestTT $ test
    [ False ~=? isPalindrome "tratata"
    , True  ~=? isPalindrome "ABBA"
    , True  ~=? isPalindrome "02022020"
    ]

isPalindrome :: String -> Bool
isPalindrome = (==) <*> reverse
