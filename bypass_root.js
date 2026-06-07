/**
 * Improved Root Bypass script for com.example.myapplication
 * Corrected to handle static field hooking and multiple Runtime.exec overloads.
 */

Java.perform(function () {
    console.log("[+] Java bypass initializing...");

    // 1. Hook Build.TAGS - Use the 'value' property for static fields in Frida
    try {
        const Build = Java.use('android.os.Build');
        Build.TAGS.value = "release-keys";
        console.log("[+] Build.TAGS intercepted: set to release-keys");
    } catch (e) {
        console.log("[!] Error hooking Build.TAGS: " + e);
    }

    // 2. Hook File.exists
    try {
        const File = Java.use('java.io.File');
        const suspiciousPaths = [
            "/system/app/Superuser.apk", "/sbin/su", "/system/bin/su",
            "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su",
            "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"
        ];

        File.exists.implementation = function () {
            const path = this.getAbsolutePath();
            if (suspiciousPaths.indexOf(path) !== -1) {
                console.log("[+] File.exists bypass for: " + path);
                return false;
            }
            return this.exists.call(this);
        };
    } catch (e) {
        console.log("[!] Error hooking File.exists: " + e);
    }

    // 3. Hook Runtime.exec overloads
    try {
        const Runtime = Java.use('java.lang.Runtime');
        const JString = Java.use('java.lang.String');

        function isSu(cmd) {
            const s = ('' + cmd).toLowerCase();
            return s === "su" || s.endsWith("/su") || s.includes(" su ");
        }

        // Overload 1: exec(String)
        Runtime.exec.overload('java.lang.String').implementation = function (cmd) {
            if (isSu(cmd)) {
                console.log("[+] Blocked Runtime.exec(String): " + cmd);
                // Return a non-existent command execution to simulate failure
                return this.exec("true");
            }
            return this.exec(cmd);
        };

        // Overload 2: exec(String[])
        Runtime.exec.overload('[Ljava.lang.String;').implementation = function (cmdArray) {
            if (cmdArray && cmdArray.length > 0 && isSu(cmdArray[0])) {
                console.log("[+] Blocked Runtime.exec(String[]): " + cmdArray[0]);
                const fakeCmd = Java.array('java.lang.String', [JString.$new("true")]);
                return this.exec(fakeCmd);
            }
            return this.exec(cmdArray);
        };

        console.log("[+] Runtime.exec hooks installed.");
    } catch (e) {
        console.log("[!] Error hooking Runtime.exec: " + e);
    }

    console.log("[*] Root bypass fully loaded.");
});
