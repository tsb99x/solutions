import Control.Monad (void)
import Test.HUnit ((~=?), runTestTT, Testable(test))
import Data.List (sort)

import qualified Data.Map as M

main :: IO ()
main = void . runTestTT $ test
    [ []     ~=? findDup [0, 1, 2, 3, 4, 5]
    , [5]    ~=? findDup [0, 5, 1, 2, 3, 4, 5]
    , [2, 5] ~=? findDup [2, 0, 1, 5, 3, 4, 5, 2]
    ]

findDup :: [Int] -> [Int]
findDup = values . notUniq . count
    where values = map fst
          notUniq = filter ((> 1) . snd)
          count = M.toList . M.fromListWith (+) . (`zip` repeat 1)
