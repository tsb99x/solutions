import System.Environment (getArgs)

main :: IO ()
main = do
    [d, m, y] <- map read <$> getArgs
    print $ toStr $ dayOfWeek d m y

{- This is an adaptation of the Sakamoto's Algorithm -}

toStr :: Int -> String
toStr 0 = "Sunday"
toStr 1 = "Monday"
toStr 2 = "Tuesday"
toStr 3 = "Wednesday"
toStr 4 = "Thursday"
toStr 5 = "Friday"
toStr 6 = "Saturday"

dayOfWeek :: Int -> Int -> Int -> Int
dayOfWeek day month year =
    (y + y `div` 4 - y `div` 100 + y `div` 400 + t month + day) `mod` 7
    where y = if month < 3 then year - 1 else year

t :: Int -> Int
t  1 = 0
t  2 = 3
t  3 = 2
t  4 = 5
t  5 = 0
t  6 = 3
t  7 = 5
t  8 = 1
t  9 = 4
t 10 = 6
t 11 = 2
t 12 = 4
