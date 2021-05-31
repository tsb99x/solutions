import System.Environment (getArgs)
import Data.List (sort)

main :: IO ()
main =  mapM_ putStrLn . sort =<< getArgs
