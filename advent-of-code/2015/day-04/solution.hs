{-
time runhaskell solution.hs
117946
3938038

________________________________________________________
Executed in    3.71 secs    fish           external
   usr time    3.65 secs    0.00 micros    3.65 secs
   sys time    0.05 secs  837.00 micros    0.05 secs
-}

module Main where

import Data.ByteString.Char8 (pack)
import Data.List (find, isPrefixOf)
import Distribution.Utils.MD5 (md5)

main :: IO ()
main = do
  putStrLn $ showSolution "00000"
  putStrLn $ showSolution "000000"
  where
    showSolution zeroes = maybe "No solutions exists!" show $ solve "ckczppom" zeroes

solve :: String -> String -> Maybe Int
solve prefix zeros =
  find isSolution [0 ..]
  where
    isSolution = isPrefixOf zeros . findMd5 . (prefix ++) . show
    findMd5 = show . md5 . pack
