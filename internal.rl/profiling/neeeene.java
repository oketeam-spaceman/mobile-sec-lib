package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public final class neeeene {
    public static final String iii0069006900690069 = "__orientation";
    public static final String i00690069i006900690069 = "__";
    public static final String i0069ii006900690069 = "result";
    public static final String ii0069i006900690069 = "Cloned";
    public static final String iiii006900690069 = "description";
    public static final String i0069i0069006900690069 = "{\"description\":\"" + nnnnnee.COULD_NOT_CHECK.l006Clllll + "\"}";
    public static final String ii00690069006900690069 = "{\"description\":\"" + nnnnnee.JSON_EXCEPTION.l006Clllll + "\"}";

    public enum nnnnnee {
        INCONSISTENT_PATH("Invalid Data Path", true),
        MULTIPLE_PID("Multiple PID same UID", true),
        INVALID_COMM_CONTENT("Invalid comm Name", true),
        COULD_NOT_CHECK("Could Not Check", false),
        JSON_EXCEPTION("Json exception", false),
        NOT_CLONED("Not Cloned", false);

        public String l006Clllll;
        public boolean ll006Cllll;

        nnnnnee(String str, boolean z) {
            this.l006Clllll = str;
            this.ll006Cllll = z;
        }

        public static nnnnnee valueOf(String str) {
            return (nnnnnee) ydyyyyy.ttt007400740074t(nnnnnee.class, str);
        }
    }
}