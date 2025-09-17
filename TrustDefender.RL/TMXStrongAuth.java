package com.threatmetrix.TrustDefender.RL;

import android.app.Activity;
import android.content.Intent;
import com.threatmetrix.internal.rl.profiling.ydyyyyy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class TMXStrongAuth {
    private static final int f006600660066fff = 65534;
    public static final String AUTH_TITLE = "title";
    public static final String AUTH_ACTION = "auth_action";
    public static final String AUTH_PROMPT = "auth_prompt";
    public static final String f0066f0066fff = "stepup";
    public static final String AUTH_CONTEXT = "auth_context";
    public static final String AUTH_METHOD = "auth_method";
    public static final String AUTH_REQUEST_ID = "auth_request_id";
    private static final Map<Integer, AuthenticationCallback> ff00660066fff = new HashMap(2);

    public enum AuthMethod {
        TMX_UNKNOWN_METHOD("unknownmethod"),
        TMX_USER_PRESENCE("tmxuserpresence"),
        TMX_DEVICE_PRESENCE("tmxdevicepresence");

        public final String name;

        AuthMethod(String str) {
            this.name = str;
        }

        public static AuthMethod kkkkk006B006B006B(String str) {
            for (AuthMethod authMethod : values()) {
                if (str.equals(authMethod.name)) {
                    return authMethod;
                }
            }
            return TMX_UNKNOWN_METHOD;
        }

        public static AuthMethod valueOf(String str) {
            return (AuthMethod) ydyyyyy.ttt007400740074t(AuthMethod.class, str);
        }
    }

    public static class AuthParamResult {

        @Nonnull
        public final AuthResult f0066ff0066ff;

        @Nullable
        public final String ff0066f0066ff;

        public AuthParamResult(@Nonnull AuthResult authResult, @Nullable String str) {
            this.f0066ff0066ff = authResult;
            this.ff0066f0066ff = str;
        }
    }

    public enum AuthResult {
        ALREADY_REGISTERED("ALREADY_REGISTERED", TMXStatusCode.TMX_StrongAuth_AlreadyRegistered),
        CONTEXT_NOT_FOUND("CONTEXT_NOT_FOUND", TMXStatusCode.TMX_StrongAuth_UserNotFound),
        DEREGISTRATION_FAILED("DEREGISTRATION_FAILED", TMXStatusCode.TMX_StrongAuth_Failed),
        DEREGISTERED("DEREGISTERED", TMXStatusCode.TMX_OK),
        MISSING_FUNCTION("MISSING_FUNCTION", TMXStatusCode.TMX_Internal_Error),
        MISSING_PARAMETER("MISSING_PARAMETER", TMXStatusCode.TMX_Internal_Error),
        NOT_SUPPORTED("NOT_SUPPORTED", TMXStatusCode.TMX_StrongAuth_Unsupported),
        REGISTRATION_FAILED("REGISTRATION_FAILED", TMXStatusCode.TMX_StrongAuth_Failed),
        REGISTRATION_CANCELLED("REGISTRATION_CANCELLED", TMXStatusCode.TMX_StrongAuth_Cancelled),
        REGISTERED("REGISTERED", TMXStatusCode.TMX_OK),
        STEPUP_CANCELLED("STEPUP_CANCELLED", TMXStatusCode.TMX_StrongAuth_Cancelled),
        STEPUP_COMPLETE("STEPUP_COMPLETE", TMXStatusCode.TMX_OK),
        STEPUP_FAILED("STEPUP_FAILED", TMXStatusCode.TMX_StrongAuth_Failed);

        public final String f00660066f0066ff;
        public final TMXStatusCode fff00660066ff;

        AuthResult(String str, TMXStatusCode tMXStatusCode) {
            this.f00660066f0066ff = str;
            this.fff00660066ff = tMXStatusCode;
        }

        public static AuthResult valueOf(String str) {
            return (AuthResult) ydyyyyy.ttt007400740074t(AuthResult.class, str);
        }
    }

    public static class AuthenticationCallback implements StrongAuthCallback {
        private final Activity f0066006600660066ff;
        private int f0066fff0066f = 0;
        private final CountDownLatch ff006600660066ff = new CountDownLatch(1);
        private int fffff0066f = (int) (Math.random() * 65534.0d);

        public AuthenticationCallback(Activity activity) {
            this.f0066006600660066ff = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k006Bk006Bk006B006B006B(int i2) {
            this.f0066fff0066f = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kk006B006Bk006B006B006B(int i2) {
            this.fffff0066f = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CountDownLatch kkk006Bk006B006B006B() {
            return this.ff006600660066ff;
        }

        @Override // com.threatmetrix.TrustDefender.RL.TMXStrongAuth.StrongAuthCallback
        public int callIntent(Intent intent) throws InterruptedException {
            try {
                this.f0066006600660066ff.startActivityForResult(intent, this.fffff0066f);
                this.ff006600660066ff.await();
                return this.f0066fff0066f;
            } catch (InterruptedException unused) {
                return 0;
            }
        }

        public int getRequestCode() {
            return this.fffff0066f;
        }
    }

    public enum AuthenticationStatus {
        TMX_STRONG_AUTH_NOT_POSSIBLE,
        TMX_STRONG_AUTH_OK,
        TMX_STRONG_AUTH_FAILED,
        TMX_STRONG_AUTH_CANCELLED;

        public static AuthenticationStatus valueOf(String str) {
            return (AuthenticationStatus) ydyyyyy.ttt007400740074t(AuthenticationStatus.class, str);
        }
    }

    public interface StrongAuthCallback {
        int callIntent(@Nullable Intent intent);
    }

    public static final class StrongAuthConfiguration {
        public String f006600660066f0066f;
        public String f00660066ff0066f;
        public String f0066f0066f0066f;
        public String ff00660066f0066f;
        public String fff0066f0066f;
        public String ffff00660066f;

        public StrongAuthConfiguration() {
        }

        public StrongAuthConfiguration(@Nonnull String str, @Nonnull String str2, @Nonnull String str3, @Nonnull String str4, @Nullable String str5, @Nonnull String str6) {
            this.ffff00660066f = str2;
            this.ff00660066f0066f = str6;
            this.f0066f0066f0066f = str4;
            this.fff0066f0066f = str3;
            this.f00660066ff0066f = str;
            this.f006600660066f0066f = str5;
        }

        public StrongAuthConfiguration setAuthAction(String str) {
            this.f00660066ff0066f = str;
            return this;
        }

        public StrongAuthConfiguration setAuthContext(String str) {
            this.f0066f0066f0066f = str;
            return this;
        }

        public StrongAuthConfiguration setAuthMethod(String str) {
            this.ffff00660066f = str;
            return this;
        }

        public StrongAuthConfiguration setAuthPrompt(String str) {
            this.ff00660066f0066f = str;
            return this;
        }

        public StrongAuthConfiguration setAuthRequestId(String str) {
            this.fff0066f0066f = str;
            return this;
        }

        public StrongAuthConfiguration setAuthTitle(String str) {
            this.f006600660066f0066f = str;
            return this;
        }
    }

    private TMXStrongAuth() {
    }

    @Nonnull
    public static AuthParamResult generateAuthParamResult(@Nonnull AuthResult authResult, @Nullable String str) {
        return new AuthParamResult(authResult, str);
    }

    public static AuthenticationCallback newAuthenticationCallback(Activity activity) {
        AuthenticationCallback authenticationCallback = new AuthenticationCallback(activity);
        int requestCode = authenticationCallback.getRequestCode();
        Map<Integer, AuthenticationCallback> map = ff00660066fff;
        synchronized (map) {
            if (map.get(Integer.valueOf(requestCode)) != null) {
                authenticationCallback.kk006B006Bk006B006B006B((int) (Math.random() * 65534.0d));
            }
            map.put(Integer.valueOf(authenticationCallback.getRequestCode()), authenticationCallback);
        }
        return authenticationCallback;
    }

    public static void processAuthenticationResult(int i2, int i3) {
        Map<Integer, AuthenticationCallback> map = ff00660066fff;
        synchronized (map) {
            AuthenticationCallback authenticationCallback = map.get(Integer.valueOf(i2));
            if (authenticationCallback != null) {
                authenticationCallback.k006Bk006Bk006B006B006B(i3);
                authenticationCallback.kkk006Bk006B006B006B().countDown();
            }
            map.remove(Integer.valueOf(i2));
        }
    }
}