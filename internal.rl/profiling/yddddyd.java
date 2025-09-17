package com.threatmetrix.internal.rl.profiling;

import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import java.lang.reflect.Method;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yddddyd extends vwvvwvw {
    private static final String q00710071qqqq = nnnnnen.yy0079y0079y0079(yddddyd.class);

    @Nullable
    private static final Method q0071q0071qqq;

    @Nullable
    private static final Class<?> qqq0071qqq;

    @Nullable
    private Point q007100710071qqq;
    private Display qq00710071qqq;

    static {
        Class<?> clsQqqqq00710071q = qqqqq00710071q(vwvvwvw.vvwvwvw.WINDOW_MANAGER);
        qqq0071qqq = clsQqqqq00710071q;
        q0071q0071qqq = qqqq007100710071q(clsQqqqq00710071q, "getDefaultDisplay", new Class[0]);
    }

    public yddddyd(@Nonnull ydydyyd ydydyydVar) {
        if (q0071q0071qqq == null) {
            return;
        }
        try {
            Object systemService = ydydyydVar.h0068h00680068h0068.getSystemService("window");
            if (systemService instanceof WindowManager) {
                this.qq00710071qqq = ((WindowManager) systemService).getDefaultDisplay();
                this.q007100710071qqq = g0067g0067gg0067();
            }
        } catch (SecurityException e2) {
            nnnnnen.nennnen.yyyyy0079y(q00710071qqqq, "User refuse granting permission {}", e2.toString());
            yyyydyd.g0067g006700670067g(e2);
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(q00710071qqqq, e3.toString());
        }
    }

    private Point g0067g0067gg0067() {
        Point point = new Point();
        this.qq00710071qqq.getRealSize(point);
        if (point.x == 0 || point.y == 0) {
            return null;
        }
        return point;
    }

    public int gg00670067gg0067() {
        if (this.qq00710071qqq == null) {
            return 0;
        }
        Point point = this.q007100710071qqq;
        if (point != null) {
            return point.x;
        }
        Point point2 = new Point();
        this.qq00710071qqq.getSize(point2);
        return point2.x;
    }

    public int ggg0067gg0067() {
        if (this.qq00710071qqq == null) {
            return 0;
        }
        Point point = this.q007100710071qqq;
        if (point != null) {
            return point.y;
        }
        Point point2 = new Point();
        this.qq00710071qqq.getSize(point2);
        return point2.y;
    }
}