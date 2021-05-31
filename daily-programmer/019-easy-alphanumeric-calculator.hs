import Data.Char (isDigit, isAlpha, toLower)

import qualified Data.Map as M

main :: IO ()
main = stats . charsCount . alphaNum . stripInfo =<< readFile "res/pg1661.txt"
    where stripInfo = concat . dropFooter . dropHeader . splitByLines
          dropHeader = init . takeWhile (/= footerStart)
          dropFooter = tail . dropWhile (/= headerEnd)
          splitByLines = lines . filter (/= '\r')
          alphaNum = filter (\c -> isAlpha c || isDigit c) . map toLower
          charsCount = M.toList . M.fromListWith (+) . flip zip (repeat 1)
          stats = mapM_ (\(k, v) -> putStrLn (show k ++ " = " ++ show v))
          headerEnd = "*** START OF THIS PROJECT GUTENBERG EBOOK THE ADVENTURES OF SHERLOCK HOLMES ***"
          footerStart = "*** END OF THIS PROJECT GUTENBERG EBOOK THE ADVENTURES OF SHERLOCK HOLMES ***"
