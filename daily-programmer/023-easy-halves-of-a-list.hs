import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))

main :: IO ()
main = void . runTestTT $ test
    [ ([1], [2, 3]) ~=? splitHalves [1, 2, 3]
    , ([1], [2])    ~=? splitHalves [1, 2]
    , ([], [1])     ~=? splitHalves [1]
    , ([], [])      ~=? splitHalves []
    ]

splitHalves :: [Int] -> ([Int], [Int])
splitHalves xs = splitAt (length xs `div` 2) xs
