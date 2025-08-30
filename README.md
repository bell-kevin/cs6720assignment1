<a name="readme-top"></a>

# 

"C:\Users\Kevin Bell\.jdks\ms-21.0.8\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2025.2\lib\idea_rt.jar=64692" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "C:\Users\Kevin Bell\IdeaProjects\csgradmath-ast-fix\target\classes;C:\Users\Kevin Bell\.m2\repository\com\github\javaparser\javaparser-core\3.25.10\javaparser-core-3.25.10.jar" astfix.ASTFixer C:\Users\Kevin Bell\IdeaProjects\csgradmath-ast-fix\input\CSGradMath.java

public class CSGradMath {

    public int Add(int a, int b) {
        int sum = 0;
        sum = a + b;
        return sum;
    }

    public int Subtract(int a, int b) {
        int ans = 0;
        ans = a - b;
        return ans;
    }
}

Wrote fixed file: C:\Users\Kevin Bell\IdeaProjects\csgradmath-ast-fix\input\CSGradMath.fixed.java

Process finished with exit code 0

--------------------------------------------------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right"><a href="#readme-top">back to top</a></p>
