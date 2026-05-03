@echo off
echo 正在编译废墟探险摄影游戏...

if not exist "out" mkdir out

javac -encoding UTF-8 -d out -sourcepath src src/com/ruinsexplorer/Main.java

if %errorlevel% neq 0 (
    echo.
    echo 编译失败！请检查错误信息。
    pause
    exit /b 1
)

echo.
echo 编译成功！
echo.
echo 运行游戏...
echo.

java -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -cp out com.ruinsexplorer.Main

pause
