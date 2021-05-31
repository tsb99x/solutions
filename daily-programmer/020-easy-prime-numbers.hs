-- Sieve of Eratosthenes Method

import Data.List (foldl')

main :: IO ()
main = print . reverse . foldl' sievePrimes [] $ [2..n]
    where n = 2000

sievePrimes :: [Int] -> Int -> [Int]
sievePrimes acc x
    | notElem 0 $ map (mod x) acc = x:acc
    | otherwise = acc
