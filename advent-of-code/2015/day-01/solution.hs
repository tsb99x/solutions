{-
time runhaskell solution.hs < input.txt
232
1783

________________________________________________________
Executed in  116.53 millis    fish           external
   usr time   79.47 millis  414.00 micros   79.06 millis
   sys time   37.80 millis  131.00 micros   37.67 millis
-}

module Main where

import Data.List (findIndex)

main :: IO ()
main = do
  input <- getLine
  let floors = scanl (+) 0 $ move <$> input
  let basementIndex = findIndex (< 0) floors
  putStrLn . show $ last floors
  putStrLn $ maybe "Santa hasn't entered the basement!" show basementIndex

move :: Char -> Int
move '(' = 1
move ')' = -1
move _ = 0
