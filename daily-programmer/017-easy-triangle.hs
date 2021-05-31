-- Apparently, this challenge was about printing a triangle of stars to a terminal.

main :: IO ()
main = mapM_ putStrLn $ triangle 10
    where triangle n = map (`replicate` '*') [1..n]
