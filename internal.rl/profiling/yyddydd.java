package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yyddydd {

    @Nullable
    public static final yydyddd qqqq007100710071;
    private static final String qqq00710071q0071 = "onConnected";
    private static final String q00710071qq00710071 = "FusedLocationApi";
    private static final String qqq0071qq0071 = "setInterval";
    private static final String q0071qqq00710071 = "API";
    private static final String qq0071qqq0071 = "removeLocationUpdates";
    private static final String qqqq00710071q = "addConnectionCallbacks";
    private static final String q0071qq00710071q = "getInstance";
    private static final String qq00710071qq0071 = "setResultCallback";
    private static final String q00710071q00710071q = "setHandler";
    private static final String q0071q007100710071q = "disconnect";
    private static final String q00710071007100710071q = "attest";
    private static final String q00710071qqq0071 = "setFastestInterval";
    private static final String qq00710071q00710071 = "PRIORITY_HIGH_ACCURACY";
    private static final String qqq007100710071q = "build";
    private static final String q007100710071q00710071 = "PRIORITY_BALANCED_POWER_ACCURACY";
    private static final String qqq0071q00710071 = "PRIORITY_NO_POWER";
    private static final String q0071qqqq0071 = "requestLocationUpdates";
    private static final String q0071007100710071q0071 = "getAdvertisingIdInfo";
    private static final String q007100710071q0071q = "addOnConnectionFailedListener";
    private static final String qq00710071q0071q = "isGooglePlayServicesAvailable";
    private static final String qq0071q0071q0071 = "onConnectionSuspended";
    private static final String qq0071qq00710071 = "SafetyNetApi";
    private static final String q00710071q0071q0071 = "onConnectionFailed";
    public static final String q0071q00710071q0071 = "onLocationChanged";
    private static final String q0071q0071q00710071 = "PRIORITY_LOW_POWER";
    private static final String q0071qq0071q0071 = "getJwsResult";
    private static final String qq0071q00710071q = "addApi";
    private static final String qq0071007100710071q = "connect";
    public static final String qq007100710071q0071 = "onResult";
    private static final String q007100710071qq0071 = "isSuccess";
    private static final String qqqqq00710071 = "getId";
    private static final String qqqqqq0071 = "getLastLocation";
    private static final String q0071q0071qq0071 = "setPriority";
    private static final String qqqq0071q0071 = "getStatus";
    private static final String q0071q0071q0071q = nnnnnen.yy0079y0079y0079(yyddydd.class);

    @Nullable
    private static String q0071qq007100710071 = null;

    public private static class ydddydd implements InvocationHandler {

        @Nullable
        public final yyyyddd qq0071q007100710071;

        public ydddydd(@Nullable yyyyddd yyyydddVar) {
            this.qq0071q007100710071 = yyyydddVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if ("onConnected".equals(method.getName())) {
                yyyyddd yyyydddVar = this.qq0071q007100710071;
                if (yyyydddVar != null) {
                    yyyydddVar.onServiceConnected();
                }
                return null;
            }
            if ("onConnectionSuspended".equals(method.getName())) {
                if (objArr != null && objArr.length > 0) {
                    nnnnnen.y0079yyy00790079(yyddydd.q0071q0071q0071q, "Connection to the Google Service is suspended, the error code is " + objArr[0]);
                }
                yyyyddd yyyydddVar2 = this.qq0071q007100710071;
                if (yyyydddVar2 != null) {
                    yyyydddVar2.onConnectionFailed();
                }
                return null;
            }
            if (!"onConnectionFailed".equals(method.getName())) {
                return yyddydd.g006700670067g00670067(this, method, objArr);
            }
            if (objArr != null && objArr.length > 0) {
                nnnnnen.y0079yyy00790079(yyddydd.q0071q0071q0071q, "Connection to the Google Service is failed. The error code is " + objArr[0]);
            }
            yyyyddd yyyydddVar3 = this.qq0071q007100710071;
            if (yyyydddVar3 != null) {
                yyyydddVar3.onConnectionFailed();
            }
            return null;
        }
    }

    public static class ydyyddd {

        @Nullable
        public final Object m006Dmmmmm;

        @Nonnull
        public final Object q00710071q007100710071;

        @Nonnull
        public final Object q0071q0071007100710071;

        @Nullable
        public final Object qq00710071007100710071;

        @Nonnull
        public final Object qqq0071007100710071;

        public ydyyddd(@Nonnull Object obj, @Nonnull Object obj2, @Nonnull Object obj3, @Nullable Object obj4, @Nullable Object obj5) {
            this.q00710071q007100710071 = obj;
            this.qqq0071007100710071 = obj2;
            this.q0071q0071007100710071 = obj3;
            this.qq00710071007100710071 = obj4;
            this.m006Dmmmmm = obj5;
        }

        public void g0067006700670067g0067(InvocationHandler invocationHandler) {
            Object objQ00710071q007100710071q;
            yydyddd yydydddVar = yyddydd.qqqq007100710071;
            if (yydydddVar == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(vwvvwvw.qq0071q007100710071q(null, yydydddVar.mmm006Dm006Dm), yydydddVar.m006D006D006Dmm006D, this.q00710071q007100710071, this.qq00710071007100710071)) == null) {
                return;
            }
            vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q, yydydddVar.m006Dmm006Dm006D, vwvvwvw.q0071qq007100710071q(yydydddVar.mmmmm006Dm.getClassLoader(), new Class[]{yydydddVar.mmmmm006Dm}, invocationHandler));
        }

        public void g0067ggg00670067(Object obj, Object obj2, InvocationHandler invocationHandler, Looper looper) {
            Object objQ00710071q007100710071q;
            yydyddd yydydddVar = yyddydd.qqqq007100710071;
            if (yydydddVar == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(vwvvwvw.qq0071q007100710071q(null, yydydddVar.mmm006Dm006Dm), yydydddVar.mm006D006Dmm006D, this.q00710071q007100710071, obj, obj2, looper)) == null) {
                return;
            }
            vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q, yydydddVar.m006Dmm006Dm006D, vwvvwvw.q0071qq007100710071q(yydydddVar.mmmmm006Dm.getClassLoader(), new Class[]{yydydddVar.mmmmm006Dm}, invocationHandler));
        }

        public void gg006700670067g0067() {
            yydyddd yydydddVar = yyddydd.qqqq007100710071;
            if (yydydddVar != null) {
                vwvvwvw.q00710071q007100710071q(this.q00710071q007100710071, yydydddVar.mm006Dmmm006D, new Object[0]);
            }
        }

        public void ggggg00670067(InvocationHandler invocationHandler, Looper looper) {
            g0067ggg00670067(this.qqq0071007100710071, this.qq00710071007100710071, invocationHandler, looper);
            g0067ggg00670067(this.q0071q0071007100710071, this.m006Dmmmmm, invocationHandler, looper);
        }
    }

    public static class yydyddd {

        @Nonnull
        public final Method m006D006D006D006D006Dm;

        @Nonnull
        public final Object m006D006D006D006Dm006D;

        @Nonnull
        public final Class<?> m006D006D006D006Dmm;

        @Nonnull
        public final Field m006D006D006Dm006Dm;

        @Nonnull
        public final Method m006D006D006Dmm006D;

        @Nonnull
        public final Class<?> m006D006D006Dmmm;

        @Nonnull
        public final Method m006D006Dm006D006Dm;

        @Nonnull
        public final Method m006D006Dm006Dm006D;

        @Nonnull
        public final Class<?> m006D006Dm006Dmm;

        @Nonnull
        public final Field m006D006Dmm006Dm;

        @Nonnull
        public final Method m006D006Dmmm006D;

        @Nullable
        public final Class<?> m006D006Dmmmm;

        @Nonnull
        public final Method m006Dm006D006D006Dm;

        @Nonnull
        public final Object m006Dm006D006Dm006D;

        @Nonnull
        public final Class<?> m006Dm006D006Dmm;

        @Nonnull
        public final Field m006Dm006Dm006Dm;

        @Nonnull
        public final Method m006Dm006Dmm006D;

        @Nonnull
        public final Class<?> m006Dm006Dmmm;

        @Nullable
        public final Method m006Dmm006D006Dm;

        @Nonnull
        public final Method m006Dmm006Dm006D;

        @Nonnull
        public final Class<?> m006Dmm006Dmm;

        @Nonnull
        public final Field m006Dmmm006Dm;

        @Nonnull
        public final Method m006Dmmmm006D;

        @Nonnull
        public final Method mm006D006D006D006Dm;

        @Nonnull
        public final Object mm006D006D006Dm006D;

        @Nonnull
        public final Class<?> mm006D006D006Dmm;

        @Nonnull
        public final Field mm006D006Dm006Dm;

        @Nonnull
        public final Method mm006D006Dmm006D;

        @Nonnull
        public final Class<?> mm006D006Dmmm;

        @Nullable
        public final Method mm006Dm006D006Dm;

        @Nonnull
        public final Method mm006Dm006Dm006D;

        @Nonnull
        public final Class<?> mm006Dm006Dmm;

        @Nonnull
        public final Field mm006Dmm006Dm;

        @Nonnull
        public final Method mm006Dmmm006D;

        @Nullable
        public final Class<?> mm006Dmmmm;

        @Nonnull
        public final Method mmm006D006D006Dm;

        @Nonnull
        public final Method mmm006D006Dm006D;

        @Nonnull
        public final Class<?> mmm006D006Dmm;

        @Nonnull
        public final Field mmm006Dm006Dm;

        @Nonnull
        public final Method mmm006Dmm006D;

        @Nonnull
        public final Class<?> mmm006Dmmm;

        @Nonnull
        public final Field mmmm006D006Dm;

        @Nonnull
        public final Method mmmm006Dm006D;

        @Nonnull
        public final Class<?> mmmm006Dmm;

        @Nonnull
        public final Class<?> mmmmm006Dm;

        @Nonnull
        public final Method mmmmmm006D;

        public class yddyddd extends Exception {
            public yddyddd() {
            }
        }

        public yydyddd() throws yddyddd {
            yydyddd yydydddVar;
            Method methodQqqq007100710071q;
            Class<?> clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_PLAY_UTILS);
            Class<?> clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_AVAILABILITY);
            Class<?> clsQqqqq00710071q3 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_API_BUILDER);
            Class<?> clsQqqqq00710071q4 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_CONNECTION_CALL_BACK);
            Class<?> clsQqqqq00710071q5 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_FAILED_CALL_BACK);
            Class<?> clsQqqqq00710071q6 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_LOCATION_SERVICES);
            Class<?> clsQqqqq00710071q7 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_API);
            Class<?> clsQqqqq00710071q8 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_API_CLIENT);
            Class<?> clsQqqqq00710071q9 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_LOCATION_REQUEST);
            Class<?> clsQqqqq00710071q10 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_LOCATION_LISTENER);
            Class<?> clsQqqqq00710071q11 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_PENDING_RESULT);
            Class<?> clsQqqqq00710071q12 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_STATUS);
            Class<?> clsQqqqq00710071q13 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_RESULT_CALL_BACK);
            Class<?> clsQqqqq00710071q14 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_SAFETY_NET);
            Class clsQqqqq00710071q15 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_SAFETY_NET_API);
            Class<?> clsQqqqq00710071q16 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_SAFETY_NET_ATTEST_RESULT);
            if ((clsQqqqq00710071q == null && clsQqqqq00710071q2 == null) || clsQqqqq00710071q3 == null || clsQqqqq00710071q4 == null || clsQqqqq00710071q5 == null || clsQqqqq00710071q6 == null || clsQqqqq00710071q7 == null || clsQqqqq00710071q8 == null || clsQqqqq00710071q9 == null || clsQqqqq00710071q10 == null || clsQqqqq00710071q11 == null || clsQqqqq00710071q12 == null || clsQqqqq00710071q13 == null || clsQqqqq00710071q14 == null || clsQqqqq00710071q15 == null || clsQqqqq00710071q16 == null) {
                throw new yddyddd();
            }
            this.mm006Dmmmm = clsQqqqq00710071q;
            this.m006D006Dmmmm = clsQqqqq00710071q2;
            this.mmm006Dmmm = clsQqqqq00710071q3;
            this.m006Dm006Dmmm = clsQqqqq00710071q4;
            this.mm006D006Dmmm = clsQqqqq00710071q5;
            this.mm006Dm006Dmm = clsQqqqq00710071q6;
            this.m006D006D006Dmmm = clsQqqqq00710071q7;
            this.m006D006Dm006Dmm = clsQqqqq00710071q8;
            this.mmm006D006Dmm = clsQqqqq00710071q9;
            this.m006Dm006D006Dmm = clsQqqqq00710071q10;
            this.mm006D006D006Dmm = clsQqqqq00710071q11;
            this.m006D006D006D006Dmm = clsQqqqq00710071q12;
            this.mmmmm006Dm = clsQqqqq00710071q13;
            this.mmmm006Dmm = clsQqqqq00710071q14;
            this.m006Dmm006Dmm = clsQqqqq00710071q16;
            Field fieldQq0071qq00710071q = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "API");
            Field fieldQq0071qq00710071q2 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "SafetyNetApi");
            Field fieldQq0071qq00710071q3 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q6, "API");
            Field fieldQq0071qq00710071q4 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q6, "FusedLocationApi");
            Field fieldQq0071qq00710071q5 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q9, "PRIORITY_NO_POWER");
            Field fieldQq0071qq00710071q6 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q9, "PRIORITY_LOW_POWER");
            Field fieldQq0071qq00710071q7 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q9, "PRIORITY_HIGH_ACCURACY");
            Field fieldQq0071qq00710071q8 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q9, "PRIORITY_BALANCED_POWER_ACCURACY");
            if (fieldQq0071qq00710071q3 == null || fieldQq0071qq00710071q4 == null || fieldQq0071qq00710071q5 == null || fieldQq0071qq00710071q6 == null || fieldQq0071qq00710071q7 == null || fieldQq0071qq00710071q8 == null || fieldQq0071qq00710071q == null || fieldQq0071qq00710071q2 == null) {
                throw new yddyddd();
            }
            this.m006Dmmm006Dm = fieldQq0071qq00710071q;
            this.mm006Dmm006Dm = fieldQq0071qq00710071q2;
            this.m006D006Dmm006Dm = fieldQq0071qq00710071q3;
            this.mmm006Dm006Dm = fieldQq0071qq00710071q4;
            this.m006Dm006Dm006Dm = fieldQq0071qq00710071q5;
            this.mm006D006Dm006Dm = fieldQq0071qq00710071q6;
            this.m006D006D006Dm006Dm = fieldQq0071qq00710071q7;
            this.mmmm006D006Dm = fieldQq0071qq00710071q8;
            Method methodQqqq007100710071q2 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "build", new Class[0]);
            Method methodQqqq007100710071q3 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "addApi", clsQqqqq00710071q7);
            Method methodQqqq007100710071q4 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "addConnectionCallbacks", clsQqqqq00710071q4);
            Method methodQqqq007100710071q5 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "addOnConnectionFailedListener", clsQqqqq00710071q5);
            Method methodQqqq007100710071q6 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "setHandler", Handler.class);
            Method methodQqqq007100710071q7 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q8, "connect", new Class[0]);
            Method methodQqqq007100710071q8 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q8, "disconnect", new Class[0]);
            Method methodQqqq007100710071q9 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q12, "isSuccess", new Class[0]);
            Method methodQqqq007100710071q10 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q11, "setResultCallback", clsQqqqq00710071q13);
            Method methodQqqq007100710071q11 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q9, "setPriority", Integer.TYPE);
            Method methodQqqq007100710071q12 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q9, "setInterval", Long.TYPE);
            Method methodQqqq007100710071q13 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q9, "setFastestInterval", Long.TYPE);
            Method methodQqqq007100710071q14 = vwvvwvw.qqqq007100710071q(fieldQq0071qq00710071q4.getType(), "getLastLocation", clsQqqqq00710071q8);
            Method methodQqqq007100710071q15 = vwvvwvw.qqqq007100710071q(fieldQq0071qq00710071q4.getType(), "requestLocationUpdates", clsQqqqq00710071q8, clsQqqqq00710071q9, clsQqqqq00710071q10, Looper.class);
            Method methodQqqq007100710071q16 = vwvvwvw.qqqq007100710071q(fieldQq0071qq00710071q4.getType(), "removeLocationUpdates", clsQqqqq00710071q8, clsQqqqq00710071q10);
            Method methodQqqq007100710071q17 = vwvvwvw.qqqq007100710071q(fieldQq0071qq00710071q2.getType(), "attest", clsQqqqq00710071q8, byte[].class);
            Method methodQqqq007100710071q18 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "getStatus", new Class[0]);
            Method methodQqqq007100710071q19 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "getJwsResult", new Class[0]);
            if (methodQqqq007100710071q2 == null || methodQqqq007100710071q7 == null || methodQqqq007100710071q9 == null || methodQqqq007100710071q8 == null || methodQqqq007100710071q3 == null || methodQqqq007100710071q11 == null || methodQqqq007100710071q12 == null || methodQqqq007100710071q13 == null || methodQqqq007100710071q4 == null || methodQqqq007100710071q5 == null || methodQqqq007100710071q10 == null || methodQqqq007100710071q14 == null || methodQqqq007100710071q15 == null || methodQqqq007100710071q16 == null || methodQqqq007100710071q17 == null || methodQqqq007100710071q18 == null || methodQqqq007100710071q19 == null || methodQqqq007100710071q6 == null) {
                throw new yddyddd();
            }
            Method methodQqqq007100710071q20 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "isGooglePlayServicesAvailable", Context.class);
            Method methodQqqq007100710071q21 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getInstance", new Class[0]);
            if (methodQqqq007100710071q21 == null) {
                methodQqqq007100710071q = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "isGooglePlayServicesAvailable", Context.class);
                if (methodQqqq007100710071q == null) {
                    throw new yddyddd();
                }
                yydydddVar = this;
            } else {
                yydydddVar = this;
                methodQqqq007100710071q = methodQqqq007100710071q20;
            }
            yydydddVar.m006D006D006D006D006Dm = methodQqqq007100710071q2;
            yydydddVar.m006Dmmmm006D = methodQqqq007100710071q7;
            yydydddVar.mm006Dm006Dm006D = methodQqqq007100710071q9;
            yydydddVar.mm006Dmmm006D = methodQqqq007100710071q8;
            yydydddVar.m006Dm006D006D006Dm = methodQqqq007100710071q3;
            yydydddVar.mm006D006D006D006Dm = methodQqqq007100710071q6;
            yydydddVar.m006Dm006Dmm006D = methodQqqq007100710071q11;
            yydydddVar.m006D006Dmmm006D = methodQqqq007100710071q12;
            yydydddVar.mmm006Dmm006D = methodQqqq007100710071q13;
            yydydddVar.m006D006Dm006D006Dm = methodQqqq007100710071q4;
            yydydddVar.mmm006D006D006Dm = methodQqqq007100710071q5;
            yydydddVar.m006Dmm006Dm006D = methodQqqq007100710071q10;
            yydydddVar.mm006Dm006D006Dm = methodQqqq007100710071q;
            yydydddVar.m006Dmm006D006Dm = methodQqqq007100710071q21;
            yydydddVar.mm006D006Dmm006D = methodQqqq007100710071q15;
            yydydddVar.m006D006D006Dmm006D = methodQqqq007100710071q16;
            yydydddVar.mmmm006Dm006D = methodQqqq007100710071q14;
            yydydddVar.mmmmmm006D = methodQqqq007100710071q17;
            yydydddVar.m006D006Dm006Dm006D = methodQqqq007100710071q18;
            yydydddVar.mmm006D006Dm006D = methodQqqq007100710071q19;
            Object objQq0071q007100710071q = vwvvwvw.qq0071q007100710071q(null, fieldQq0071qq00710071q5);
            Object objQq0071q007100710071q2 = vwvvwvw.qq0071q007100710071q(null, fieldQq0071qq00710071q6);
            Object objQq0071q007100710071q3 = vwvvwvw.qq0071q007100710071q(null, fieldQq0071qq00710071q7);
            Object objQq0071q007100710071q4 = vwvvwvw.qq0071q007100710071q(null, fieldQq0071qq00710071q8);
            if (objQq0071q007100710071q == null || objQq0071q007100710071q2 == null || objQq0071q007100710071q3 == null || objQq0071q007100710071q4 == null) {
                throw yydydddVar.new yddyddd();
            }
            yydydddVar.m006Dm006D006Dm006D = objQq0071q007100710071q;
            yydydddVar.mm006D006D006Dm006D = objQq0071q007100710071q3;
            yydydddVar.m006D006D006D006Dm006D = objQq0071q007100710071q4;
        }
    }

    public interface yyyyddd {
        void onConnectionFailed();

        void onServiceConnected();
    }

    static {
        yydyddd yydydddVar = null;
        try {
            yydydddVar = new yydyddd();
        } catch (yydyddd.yddyddd unused) {
            nnnnnen.nennnen.y0079007900790079yy(q0071q0071q0071q, "Can't get all requirements via reflection");
        }
        qqqq007100710071 = yydydddVar;
    }

    @Nullable
    public static Object g006700670067g00670067(@Nonnull Object obj, @Nonnull Method method, @Nullable Object[] objArr) {
        if ("toString".equals(method.getName())) {
            return method.getName();
        }
        if ("hashCode".equals(method.getName())) {
            return Integer.valueOf(obj.hashCode());
        }
        if (!"equals".equals(method.getName())) {
            return null;
        }
        boolean z = true;
        if (objArr != null && objArr.length == 2 && !objArr[0].equals(objArr[1])) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static boolean g00670067g006700670067(Object obj) {
        Object objQ00710071q007100710071q;
        yydyddd yydydddVar = qqqq007100710071;
        if (yydydddVar == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(obj, yydydddVar.m006D006Dm006Dm006D, new Object[0])) == null) {
            return false;
        }
        Object objQ00710071q007100710071q2 = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q, yydydddVar.mm006Dm006Dm006D, new Object[0]);
        return (objQ00710071q007100710071q2 instanceof Boolean) && ((Boolean) objQ00710071q007100710071q2).booleanValue();
    }

    private static Object g00670067gg00670067(Context context, @Nullable yyyyddd yyyydddVar, @Nullable Handler handler) {
        Object objQ00710071q007100710071q;
        Object objQ00710071q007100710071q2;
        Object objQ00710071q007100710071q3;
        yydyddd yydydddVar = qqqq007100710071;
        if (yydydddVar == null || !g0067gg006700670067(context)) {
            return null;
        }
        ydddydd ydddyddVar = new ydddydd(yyyydddVar);
        Object objQ007100710071q00710071q = vwvvwvw.q007100710071q00710071q(yydydddVar.mmm006Dmmm, new Class[]{Context.class}, new Object[]{context});
        if (objQ007100710071q00710071q == null) {
            return null;
        }
        Object objQ00710071q007100710071q4 = vwvvwvw.q00710071q007100710071q(objQ007100710071q00710071q, yydydddVar.m006D006Dm006D006Dm, vwvvwvw.q0071qq007100710071q(yydydddVar.m006Dm006Dmmm.getClassLoader(), new Class[]{yydydddVar.m006Dm006Dmmm}, ydddyddVar));
        if (objQ00710071q007100710071q4 == null) {
            return null;
        }
        Object objQ00710071q007100710071q5 = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q4, yydydddVar.mmm006D006D006Dm, vwvvwvw.q0071qq007100710071q(yydydddVar.mm006D006Dmmm.getClassLoader(), new Class[]{yydydddVar.mm006D006Dmmm}, ydddyddVar));
        if (objQ00710071q007100710071q5 == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q5, yydydddVar.m006Dm006D006D006Dm, vwvvwvw.qq0071q007100710071q(null, yydydddVar.m006D006Dmm006Dm))) == null || (objQ00710071q007100710071q2 = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q, yydydddVar.m006Dm006D006D006Dm, vwvvwvw.qq0071q007100710071q(null, yydydddVar.m006Dmmm006Dm))) == null) {
            return null;
        }
        if ((handler != null && (objQ00710071q007100710071q2 = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q2, yydydddVar.mm006D006D006D006Dm, handler)) == null) || (objQ00710071q007100710071q3 = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q2, yydydddVar.m006D006D006D006D006Dm, new Object[0])) == null) {
            return null;
        }
        vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q3, yydydddVar.m006Dmmmm006D, new Object[0]);
        return objQ00710071q007100710071q3;
    }

    @Nullable
    public static String g0067g0067g00670067(Context context) {
        Object objQ00710071q007100710071q;
        if (q0071qq007100710071 == null && g0067gg006700670067(context)) {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_ADVERTISING_ID);
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GOOGLE_ADVERTISING_INFO);
            Method methodQqqq007100710071q = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getId", new Class[0]);
            Method methodQqqq007100710071q2 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getAdvertisingIdInfo", Context.class);
            if (clsQqqqq00710071q == null || clsQqqqq00710071q2 == null || methodQqqq007100710071q == null || methodQqqq007100710071q2 == null) {
                return null;
            }
            Object objQ00710071q007100710071q2 = vwvvwvw.q00710071q007100710071q(null, methodQqqq007100710071q2, context);
            if (objQ00710071q007100710071q2 != null && (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q2, methodQqqq007100710071q, new Object[0])) != null) {
                q0071qq007100710071 = String.valueOf(objQ00710071q007100710071q);
            }
        }
        return q0071qq007100710071;
    }

    public static boolean g0067gg006700670067(Context context) {
        Object objQ00710071q007100710071q;
        yydyddd yydydddVar = qqqq007100710071;
        if (context == null) {
            nnnnnen.yyy0079y00790079(q0071q0071q0071q, "Null context");
            return false;
        }
        if (yydydddVar == null) {
            return false;
        }
        Object objQ00710071q007100710071q2 = vwvvwvw.q00710071q007100710071q(null, yydydddVar.m006Dmm006D006Dm, new Object[0]);
        if (objQ00710071q007100710071q2 != null && (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q2, yydydddVar.mm006Dm006D006Dm, context)) != null && objQ00710071q007100710071q.equals(0)) {
            return true;
        }
        Object objQ00710071q007100710071q3 = vwvvwvw.q00710071q007100710071q(null, yydydddVar.mm006Dm006D006Dm, context);
        return objQ00710071q007100710071q3 != null && objQ00710071q007100710071q3.equals(0);
    }

    private static int gg00670067g00670067(int i2) {
        yydyddd yydydddVar = qqqq007100710071;
        return ((Integer) (yydydddVar != null ? (i2 == 1 || i2 == 2 || i2 != 3) ? yydydddVar.m006D006D006D006Dm006D : yydydddVar.mm006D006D006Dm006D : 102)).intValue();
    }

    public static boolean gg0067g006700670067() {
        return qqqq007100710071 != null;
    }

    public static void ggg0067006700670067(Context context, byte[] bArr, InvocationHandler invocationHandler) {
        yydyddd yydydddVar = qqqq007100710071;
        Object objG00670067gg00670067 = g00670067gg00670067(context, null, null);
        if (yydydddVar == null || objG00670067gg00670067 == null) {
            return;
        }
        vwvvwvw.q00710071q007100710071q(vwvvwvw.q00710071q007100710071q(vwvvwvw.qq0071q007100710071q(null, yydydddVar.mm006Dmm006Dm), yydydddVar.mmmmmm006D, objG00670067gg00670067, bArr), yydydddVar.m006Dmm006Dm006D, vwvvwvw.q0071qq007100710071q(yydydddVar.mmmmm006Dm.getClassLoader(), new Class[]{yydydddVar.mmmmm006Dm}, invocationHandler));
    }

    private static Object ggg0067g00670067(long j2, long j3, int i2) {
        yydyddd yydydddVar = qqqq007100710071;
        if (yydydddVar == null) {
            return null;
        }
        Object objQ007100710071q00710071q = vwvvwvw.q007100710071q00710071q(yydydddVar.mmm006D006Dmm, null, null);
        vwvvwvw.q00710071q007100710071q(objQ007100710071q00710071q, yydydddVar.m006D006Dmmm006D, Long.valueOf(j2));
        vwvvwvw.q00710071q007100710071q(objQ007100710071q00710071q, yydydddVar.mmm006Dmm006D, Long.valueOf(j3));
        vwvvwvw.q00710071q007100710071q(objQ007100710071q00710071q, yydydddVar.m006Dm006Dmm006D, Integer.valueOf(i2));
        return objQ007100710071q00710071q;
    }

    @Nullable
    public static ydyyddd gggg006700670067(Context context, long j2, long j3, int i2, yyyyddd yyyydddVar, InvocationHandler invocationHandler, InvocationHandler invocationHandler2, Handler handler) {
        Object objG00670067gg00670067;
        yydyddd yydydddVar = qqqq007100710071;
        if (yydydddVar == null || (objG00670067gg00670067 = g00670067gg00670067(context, yyyydddVar, handler)) == null) {
            return null;
        }
        Object objGgg0067g00670067 = ggg0067g00670067(j2, j3, gg00670067g00670067(i2));
        Object objGgg0067g006700672 = ggg0067g00670067(j2, j3, ((Integer) yydydddVar.m006Dm006D006Dm006D).intValue());
        if (objGgg0067g00670067 != null && objGgg0067g006700672 != null) {
            return new ydyyddd(objG00670067gg00670067, objGgg0067g00670067, objGgg0067g006700672, vwvvwvw.q0071qq007100710071q(yydydddVar.m006Dm006D006Dmm.getClassLoader(), new Class[]{yydydddVar.m006Dm006D006Dmm}, invocationHandler), vwvvwvw.q0071qq007100710071q(yydydddVar.m006Dm006D006Dmm.getClassLoader(), new Class[]{yydydddVar.m006Dm006D006Dmm}, invocationHandler2));
        }
        return null;
    }
}