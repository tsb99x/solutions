{-
time runhaskell solution.hs < input.txt
1586300
3737498

________________________________________________________
Executed in  155.86 millis    fish           external
   usr time  119.35 millis  528.00 micros  118.82 millis
   sys time   37.22 millis  145.00 micros   37.07 millis
-}
{-# LANGUAGE OverloadedStrings #-}

module Main where

import Data.List (sort)
import Data.Text qualified as T
import Text.Read (readMaybe)

main :: IO ()
main = do
  input <- lines <$> getContents
  let sizes = mapM parseSize input
  let wrapping = sum . fmap calcWrapping <$> sizes
  let ribbon = sum . fmap calcRibbon <$> sizes
  putStrLn $ either id show wrapping
  putStrLn $ either id show ribbon

parseSize :: String -> Either String (Int, Int, Int)
parseSize s = convert $ fmap (readMaybe . T.unpack) $ T.splitOn "x" $ T.pack s
  where
    convert [Just l, Just w, Just h] = Right (l, w, h)
    convert _ = Left $ "Line '" ++ s ++ "' is not of proper format (NxNxN)!"

calcWrapping :: (Int, Int, Int) -> Int
calcWrapping (l, w, h) = 2 * l * w + 2 * w * h + 2 * h * l + slack
  where
    slack = product smallestSide
    smallestSide = take 2 $ sort [l, w, h]

calcRibbon :: (Int, Int, Int) -> Int
calcRibbon (l, w, h) = 2 * sum smallestSides + bow
  where
    bow = l * w * h
    smallestSides = take 2 $ sort [l, w, h]
