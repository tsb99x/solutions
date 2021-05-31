import System.Environment (getArgs)
import Data.List (unfoldr)
import Text.Read (readMaybe)
import Data.Maybe (fromMaybe)

main :: IO ()
main = do
    (chunkSize:as) <- getArgs
    output $ reverseChunks (readInt chunkSize) as
    where output = putStrLn . unwords

reverseChunks :: Int -> [String] -> [String]
reverseChunks size = concatMap reverse . chunk
    where chunk = takeWhile (not . null) . unfoldr (Just . splitAt size)

readInt :: String -> Int
readInt = fromMaybe (error "only int values are allowed") . readMaybe
