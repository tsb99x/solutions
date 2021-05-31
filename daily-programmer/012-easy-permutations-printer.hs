import Data.List (delete)

main :: IO ()
main = mapM_ putStrLn . permutations =<< getLine

{- While there is `permutations` in `Data.List`, here is another variant -}

permutations :: String -> [String]
permutations [] = [[]]
permutations str = concatMap permute str
    where permute ch = map (ch:) $ permutations $ delete ch str
