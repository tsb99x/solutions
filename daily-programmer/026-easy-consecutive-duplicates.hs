import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))

main :: IO ()
main = void . runTestTT $ test
    [ ("balons", "lo")                     ~=? extractConsDup "balloons"
    , ("dailyprogramer", "dailyprogramer") ~=? extractConsDup "ddaaiillyypprrooggrraammeerr"
    , ("abcdeded", "abcd")                 ~=? extractConsDup "aabbccddeded"
    , ("flaby aples", "bap")               ~=? extractConsDup "flabby aapples"
    ]

extractConsDup :: String -> (String, String)
extractConsDup = foldr separateDup ("", "")

separateDup :: Char -> (String, String) -> (String, String)
separateDup c (x:xs, ys) | c == x = (x:xs, c:ys)
separateDup c (  xs, ys)          = (c:xs,   ys)
