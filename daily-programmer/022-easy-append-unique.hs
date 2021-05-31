-- This spec would not work for Haskell homogenous lists, so I am chaning it a bit

import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))
import Data.List (nub)

main :: IO ()
main = void . runTestTT $ test
    [ ["a", "b", "c", "1", "4", "x", "34"] ~=? appendUnique ["a", "b", "c", "1", "4"] ["a", "x", "34", "4"]
    ]

appendUnique :: [String] -> [String] -> [String]
appendUnique xs ys = nub $ xs ++ ys
