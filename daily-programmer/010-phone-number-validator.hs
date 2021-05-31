import System.Environment (getArgs)
import Data.Char (isDigit)

main :: IO ()
main = mapM_ (putStrLn . convert . process) =<< getArgs
    where process number = (number, validate number)
          convert (number, result) = number ++ " : " ++ show result

validate :: String -> Bool
validate number
    | masked == "#######"        = True
    | masked == "### ####"       = True
    | masked == "###-####"       = True
    | masked == "###.####"       = True
    | masked == "##########"     = True
    | masked == "### ### ####"   = True
    | masked == "###-###-####"   = True
    | masked == "###.###.####"   = True
    | masked == "(###)#######"   = True
    | masked == "(###)### ####"  = True
    | masked == "(###)###-####"  = True
    | masked == "(###)###.####"  = True
    | masked == "(###) #######"  = True
    | masked == "(###) ### ####" = True
    | masked == "(###) ###-####" = True
    | masked == "(###) ###.####" = True
    | otherwise                  = False
    where masked = map mask number
          mask c = if isDigit c then '#' else c
