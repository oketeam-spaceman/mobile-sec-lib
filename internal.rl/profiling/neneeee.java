package com.threatmetrix.internal.rl.profiling;

import com.facebook.internal.NativeProtocol;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes8.dex */
public class neneeee {
    private static final int v007600760076vvv = -1;
    private static final int v0076vv0076vv = 1048576;
    private static final int vv00760076vvv = 16;
    private static final int vvvv0076vv = 4096;
    private static final String v00760076vvvv = vvwwwvw.qqqq0071qq0071("h\u0011\u0016\u000e\u0003=\u0011|\u00029{\u0007\u0005\ny\u0002\u00071\u0006}s\u0006|pm}mkr~>#", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396211), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559));
    private static final String vvv0076vvv = vvwwwvw.qq0071q0071qq0071("\u0003-4.%a68&8;g-9.A:3=DpF4;tKE=QJ@?QCCLZ", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266936)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039584), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017)));
    private static final String v0076v0076vvv = vvwwwvw.qqqq0071qq0071("\u0014<A9.h=5+=4(%5%#]\"2 (-W+/%\u0019lQ", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124009)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556));
    private static final String vv0076vvvv = nnnnnen.yy0079y0079y0079(neneeee.class);
    public boolean vv0076v0076vv = false;
    public long v00760076v0076vv = 0;
    public long vvv00760076vv = 0;
    public int v0076v00760076vv = 0;
    public int vv007600760076vv = 0;
    public int v0076007600760076vv = 0;
    public int vvvvv0076v = 0;
    public int v0076vvv0076v = 0;
    public int vv0076vv0076v = 0;
    public int v00760076vv0076v = 0;
    public int vvv0076v0076v = 0;
    public int v0076v0076v0076v = 0;
    public int vv00760076v0076v = 0;
    public int v007600760076v0076v = 0;
    public int vvvv00760076v = 0;
    public int v0076vv00760076v = 0;
    public int vv0076v00760076v = 0;
    public int v00760076v00760076v = 0;
    public int vvv007600760076v = 0;
    public String v0076v007600760076v = "";
    public String vv0076007600760076v = "";
    public String v00760076007600760076v = "";
    public String vvvvvv0076 = "";
    public String v0076vvvv0076 = "";
    public final List<String> vv0076vvv0076 = new ArrayList();
    public final List<String> v00760076vvv0076 = new ArrayList();
    public final List<String> vvv0076vv0076 = new ArrayList();

    @Nullable
    public HashSet<String> v0076v0076vv0076 = null;

    private void k006B006B006B006B006Bkk(@Nonnull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String strQq0071q0071qq0071;
        int next = xmlPullParser.next();
        this.v0076v0076vv0076 = new HashSet<>();
        String name = "";
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next != 4) {
                        nnnnnen.nennnen.y0079007900790079yy(vv0076vvvv, vvwwwvw.qqqq0071qq0071("Isztk(~xp\u0005}sr\u0005vv3y\f{\u0006\r9\u000f\u0015\r\u0003X?", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))) + next);
                    } else if (name != null) {
                        if (name.equals(vvwwwvw.qq0071q0071qq0071("Q", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124091)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124209)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))) {
                            this.v0076v0076vv0076.add(xmlPullParser.getText());
                        } else {
                            str = vv0076vvvv;
                            strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071(",V]WN\u000b`NU\u000fS``gYcj\u0017mg_slbaseen|>%", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396131), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266939)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))) + name;
                        }
                    }
                } else if (xmlPullParser.getName().equals(vvwwwvw.qqqq0071qq0071("\u001b&", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266736)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124025))))) {
                    return;
                }
                next = xmlPullParser.next();
            } else {
                str = vv0076vvvv;
                strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071("7hVW5x4=\u0012+\u0015Ht\bc}__P^qN#1Q/\u0010\u000f\n\nflc\\CSH", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039695), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204));
            }
            nnnnnen.nennnen.yyyyyy0079(str, strQq0071q0071qq0071);
            next = xmlPullParser.next();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x037e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k006B006Bkkk006Bk(String str, XmlPullParser xmlPullParser) {
        char c2;
        if (str == null) {
        }
        switch (str.hashCode()) {
            case 68:
                if (!str.equals(vvwwwvw.qq0071q0071qq0071("\u0012", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124093)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124117)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))))) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 2;
                    break;
                }
            case 78:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("f", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124106)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124194)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)))) {
                    c2 = 4;
                    break;
                }
                break;
            case 79:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("k", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266808)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266913)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))))) {
                    c2 = 1;
                    break;
                }
                break;
            case 81:
                if (str.equals(vvwwwvw.qq0071q0071qq0071(")", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266876)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396158), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))))) {
                    c2 = 3;
                    break;
                }
                break;
            case 83:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("\u007f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039597), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124205)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)))) {
                    c2 = 5;
                    break;
                }
                break;
            case 119:
                if (str.equals(vvwwwvw.qqqq0071qq0071("\\", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039689), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)))) {
                    c2 = 0;
                    break;
                }
                break;
            case 2651:
                if (str.equals(vvwwwvw.qq0071q0071qq0071(",&", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039799), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396034), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))))) {
                    c2 = 6;
                    break;
                }
                break;
            case 2653:
                if (str.equals(vvwwwvw.qqqq0071qq0071("FD", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396041), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266918))))) {
                    c2 = 7;
                    break;
                }
                break;
            case 65540:
                if (str.equals(vvwwwvw.qqqq0071qq0071("GFK", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)))) {
                    c2 = '\f';
                    break;
                }
                break;
            case NativeProtocol.MESSAGE_GET_LIKE_STATUS_REQUEST /* 65542 */:
                if (str.equals(vvwwwvw.qqqq0071qq0071("\u001a\u001b ", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266764)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039561)))) {
                    c2 = 17;
                    break;
                }
                break;
            case NativeProtocol.MESSAGE_GET_AK_SEAMLESS_TOKEN_REPLY /* 65545 */:
                if (str.equals(vvwwwvw.qqqq0071qq0071("IHN", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266885)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))) {
                    c2 = '\r';
                    break;
                }
                break;
            case 65552:
                if (str.equals(vvwwwvw.qqqq0071qq0071("\"!.", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266777)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))) {
                    c2 = 15;
                    break;
                }
                break;
            case 65554:
                if (str.equals(vvwwwvw.qqqq0071qq0071("}#'", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396045), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))))) {
                    c2 = 18;
                    break;
                }
                break;
            case 65555:
                if (str.equals(vvwwwvw.qqqq0071qq0071("xy\b", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396133), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196)))) {
                    c2 = 19;
                    break;
                }
                break;
            case 65556:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("a\u007f\u001d", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266803)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124086)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)))) {
                    c2 = 16;
                    break;
                }
                break;
            case 81863:
                if (str.equals(vvwwwvw.qqqq0071qq0071("vcv", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396144), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))))) {
                    c2 = 23;
                    break;
                }
                break;
            case 82311:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("0,\u001f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039667), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396188), (char) (2089396201 ^ jhjjhjj.qqqqq0071q0071())))) {
                    c2 = 22;
                    break;
                }
                break;
            case 83861:
                if (str.equals(vvwwwvw.qqqq0071qq0071("^NO", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039689), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))))) {
                    c2 = '\b';
                    break;
                }
                break;
            case 83866:
                if (str.equals(vvwwwvw.qq0071q0071qq0071(">,0", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396065), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197), (char) (2089396201 ^ jhjjhjj.qqqqq0071q0071())))) {
                    c2 = '\t';
                    break;
                }
                break;
            case 83873:
                if (str.equals(vvwwwvw.qqqq0071qq0071("_)A", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039563), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)))) {
                    c2 = '\n';
                    break;
                }
                break;
            case 83875:
                if (str.equals(vvwwwvw.qq0071q0071qq0071("\u0015m\u001c", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039585), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396136), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)))) {
                    c2 = 20;
                    break;
                }
                break;
            case 83876:
                if (str.equals(vvwwwvw.qqqq0071qq0071(">.>", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396100), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)))) {
                    c2 = 21;
                    break;
                }
                break;
            case 2031979:
                if (str.equals(vvwwwvw.qqqq0071qq0071("%tI8", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124096)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928))))) {
                    c2 = 14;
                    break;
                }
                break;
            case 2600270:
                if (str.equals(vvwwwvw.qqqq0071qq0071("\u0018a\u007f\u001a", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266734)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))))) {
                    c2 = 11;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.v0076v007600760076v = xmlPullParser.getText();
                break;
            case 1:
                this.v00760076v0076vv = Long.parseLong(xmlPullParser.getText());
                break;
            case 2:
                this.vvv00760076vv = Long.parseLong(xmlPullParser.getText());
                break;
            case 3:
                this.v0076v00760076vv = Integer.parseInt(xmlPullParser.getText());
                break;
            case 4:
                this.vv0076007600760076v = xmlPullParser.getText();
                break;
            case 5:
                this.vvvvvv0076 = xmlPullParser.getText();
                break;
            case 6:
                this.v00760076007600760076v = xmlPullParser.getText();
                break;
            case 7:
                this.vv007600760076vv = Integer.parseInt(xmlPullParser.getText());
                break;
            case '\b':
                this.v0076007600760076vv = Integer.parseInt(xmlPullParser.getText());
                break;
            case '\t':
                this.vvvvv0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case '\n':
                this.v0076vvv0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 11:
                this.vv0076vv0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case '\f':
                this.v00760076vv0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case '\r':
                this.vvv0076v0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 14:
                this.vvv007600760076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 15:
                this.v0076v0076v0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 16:
                this.vv00760076v0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 17:
                this.v007600760076v0076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 18:
                this.vvvv00760076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 19:
                this.v0076vv00760076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 20:
                this.vv0076v00760076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 21:
                this.v00760076v00760076v = Integer.parseInt(xmlPullParser.getText());
                break;
            case 22:
                this.v0076vvvv0076 = xmlPullParser.getText();
                break;
            case 23:
                this.vv0076v0076vv = Integer.parseInt(xmlPullParser.getText()) > 0;
                break;
        }
    }

    private void k006Bk006B006B006Bkk(@Nonnull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String strQqqq0071qq0071;
        int next = xmlPullParser.next();
        String name = "";
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next != 4) {
                        nnnnnen.nennnen.y0079007900790079yy(vv0076vvvv, vvwwwvw.qq0071q0071qq0071("Nx\u007fyp-\u0004}u\n\u0003xw\n{{8~\u0011\u0001\u000b\u0012>\u0014\u001a\u0012\b]D", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039743), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396011), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)) + next);
                    } else if (name != null) {
                        if (name.equals(vvwwwvw.qq0071q0071qq0071(" \u001f#", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124216)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124078)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))))) {
                            this.vvv0076vv0076.add(xmlPullParser.getText());
                        } else {
                            str = vv0076vvvv;
                            strQqqq0071qq0071 = vvwwwvw.qq0071q0071qq0071("gT\u00199S67%oz*\u0002:\u0014v\t\nWiI\u000eX67;Z\u001cY6R\u0001X", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124128)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039792), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)) + name;
                        }
                    }
                } else if (xmlPullParser.getName().equals(vvwwwvw.qq0071q0071qq0071("/.5", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039744), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039760), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)))) {
                    return;
                }
                next = xmlPullParser.next();
            } else {
                str = vv0076vvvv;
                strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("\u0007182)e:<*<?k1=2E>7AHtJ8?xOIAUNDCUGGP^", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395973), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197));
            }
            nnnnnen.nennnen.yyyyyy0079(str, strQqqq0071qq0071);
            next = xmlPullParser.next();
        }
    }

    @Nullable
    public static String k006Bkk006B006Bkk(@Nullable InputStream inputStream, @Nullable String str, @Nullable String str2) {
        if (inputStream == null) {
            return null;
        }
        return nneeeen.j006Ajjjj006A(kkkk006B006Bkk(inputStream), str, str2);
    }

    private void k006Bkkkk006Bk(@Nonnull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String name = "";
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 0) {
                nnnnnen.nennnen.yyyyyy0079(vv0076vvvv, vvwwwvw.qq0071q0071qq0071("uAHB9u*,\u001a,/{AMBUN'18d:GN\b^X0D=32DVV_m", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124066)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039804), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))));
            } else if (next == 2) {
                name = xmlPullParser.getName();
            } else if (next != 3) {
                if (next != 4) {
                    nnnnnen.y00790079y0079y0079(vv0076vvvv, vvwwwvw.qqqq0071qq0071("\"LSMD\u0001WQI]VLK]OO\fRdT^e\u0012gme[1\u0018", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395998), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124025))) + next);
                } else if (name != null) {
                    if (name.equals(vvwwwvw.qqqq0071qq0071("}", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266692)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)))) {
                        String text = xmlPullParser.getText();
                        if (text.indexOf(46) < 0) {
                            text = vvwwwvw.qqqq0071qq0071("!-\"/+$\u001ef(\u001c(\"\u001d&%\u001a\u001f\u001d[", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396083), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)) + text;
                        }
                        arrayList.add(text);
                    } else {
                        nnnnnen.nennnen.y0079007900790079yy(vv0076vvvv, vvwwwvw.qq0071q0071qq0071("\b4rC!X\n\f6n}][T\u001cTb2qs1GU&\u001a#B%\u0004b2'", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039745), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124128)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)) + name);
                    }
                }
            } else if (xmlPullParser.getName().equals(vvwwwvw.qqqq0071qq0071("dk", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396103), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))))) {
                return;
            }
        }
    }

    private void kk006B006B006B006Bkk(@Nonnull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String strQqqq0071qq0071;
        int next = xmlPullParser.next();
        String name = "";
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next != 4) {
                        nnnnnen.y00790079y0079y0079(vv0076vvvv, vvwwwvw.qqqq0071qq0071("\f491&`5-#5, \u001d-\u001d\u001bU\u001a*\u0018 %O#'\u001d\u0011dI", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266801)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))) + next);
                    } else if (name != null) {
                        if (name.equals(vvwwwvw.qqqq0071qq0071("!", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039634), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)))) {
                            this.v00760076vvv0076.add(xmlPullParser.getText());
                        } else {
                            str = vv0076vvvv;
                            strQqqq0071qq0071 = vvwwwvw.qq0071q0071qq0071("\u0002,3-$`6$+d)66=/9@lC=5IB87I;;DR\u0014z", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039633), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124134)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)) + name;
                        }
                    }
                } else if (xmlPullParser.getName().equals(vvwwwvw.qq0071q0071qq0071("l:", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396042), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039628), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)))) {
                    return;
                }
                next = xmlPullParser.next();
            } else {
                str = vv0076vvvv;
                strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("7\u0010\u0004d:+\u001bSg|\u0001\u0006u\u0007\u000fz0>n\rO{z\u0005TNd-^\u0004\u0015.g}V\u0018T", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124216)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207));
            }
            nnnnnen.nennnen.yyyyyy0079(str, strQqqq0071qq0071);
            next = xmlPullParser.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean kk006Bkkk006Bk(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        char c2;
        String name = xmlPullParser.getName();
        int iHashCode = name.hashCode();
        if (iHashCode != 2216) {
            if (iHashCode != 2474) {
                if (iHashCode != 2563) {
                    if (iHashCode != 2568) {
                        c2 = (iHashCode == 67532 && name.equals(vvwwwvw.qq0071q0071qq0071("\u0017\u0016\u001d", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396165), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)))) ? (char) 4 : (char) 65535;
                    } else if (name.equals(vvwwwvw.qq0071q0071qq0071("\u0002\u000b", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124197)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266890)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))))) {
                        c2 = 1;
                    }
                } else if (name.equals(vvwwwvw.qqqq0071qq0071("\u001ay", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039624), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)))) {
                    c2 = 0;
                }
            } else if (name.equals(vvwwwvw.qqqq0071qq0071("z\u0004", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266750)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)))) {
                c2 = 2;
            }
        } else if (name.equals(vvwwwvw.qq0071q0071qq0071("z\u0017", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039588), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123970)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928))))) {
            c2 = 3;
        }
        if (c2 == 0) {
            kkkkkk006Bk(xmlPullParser);
        } else if (c2 == 1) {
            k006Bkkkk006Bk(xmlPullParser);
        } else if (c2 == 2) {
            k006B006B006B006B006Bkk(xmlPullParser);
        } else if (c2 == 3) {
            kk006B006B006B006Bkk(xmlPullParser);
        } else {
            if (c2 != 4) {
                return false;
            }
            k006Bk006B006B006Bkk(xmlPullParser);
        }
        return true;
    }

    public static byte[] kkkk006B006Bkk(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                long j2 = 0;
                do {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    j2 += i2;
                } while (j2 < 1048576);
                nnnnnen.nennnen.y0079007900790079yy(vv0076vvvv, vvwwwvw.qqqq0071qq0071("g|\u0015=\u0005\t\r\u0007B\u0017\u000e \fG\u001b\u000f\f\u000f\u0015\u0013\u0013", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266783)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266918))));
                byteArrayOutputStream.close();
                return null;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private void kkkkkk006Bk(@Nonnull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String strQqqq0071qq0071;
        int next = xmlPullParser.next();
        String name = "";
        while (next != 1) {
            if (next != 0) {
                if (next == 2) {
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next != 4) {
                        nnnnnen.nennnen.y0079007900790079yy(vv0076vvvv, vvwwwvw.qqqq0071qq0071("\u0017?H@9sLD>PK?@PDB`%9'38f:B80\u0004l", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266755)), (char) ((-1135124026) ^ jjhjhjj.q00710071qq0071q0071())) + next);
                    } else if (name != null) {
                        if (name.equals(vvwwwvw.qqqq0071qq0071("r", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124077)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026))))) {
                            this.vv0076vvv0076.add(xmlPullParser.getText());
                        } else {
                            str = vv0076vvvv;
                            strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("k\u0016\u001d\u0017\u000eJ \u000e\u0015N\u0013  '\u0019#*V-'\u001f3,\"!3%%.<}d", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266879)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))) + name;
                        }
                    }
                } else if (xmlPullParser.getName().equals(vvwwwvw.qq0071q0071qq0071("\u001f#", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124074)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395992), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))))) {
                    return;
                }
                next = xmlPullParser.next();
            } else {
                str = vv0076vvvv;
                strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("\b~H$k{e\t8(\"5HW94\u0001l0P>M\u0012\u001eI|Z\n\tU \u0005wM\r]\u0005", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396211), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554));
            }
            nnnnnen.nennnen.yyyyyy0079(str, strQqqq0071qq0071);
            next = xmlPullParser.next();
        }
    }

    public void k006B006Bk006B006Bkk(@Nullable InputStream inputStream) throws XmlPullParserException, IOException {
        if (inputStream == null) {
            return;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new InputStreamReader(inputStream));
            String name = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        name = null;
                    } else if (eventType == 4) {
                        k006B006Bkkk006Bk(name, xmlPullParserNewPullParser);
                    }
                } else if (!kk006Bkkk006Bk(xmlPullParserNewPullParser)) {
                    name = xmlPullParserNewPullParser.getName();
                }
            }
        } catch (InterruptedIOException unused) {
            throw new InterruptedIOException();
        } catch (IOException e2) {
            nnnnnen.nennnen.yy00790079y0079y(vv0076vvvv, vvwwwvw.qq0071q0071qq0071("\u0019Yvw\u0010mI8", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039577), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124028)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554)), e2);
        } catch (XmlPullParserException e3) {
            nnnnnen.yyyy0079y0079(vv0076vvvv, vvwwwvw.qq0071q0071qq0071("TJJ\u001fPbtvi%Kyzx|", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266869)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396023), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))), e3);
        }
    }

    public boolean kk006Bk006B006Bkk() {
        String str = this.v0076v007600760076v;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public void kkk006B006B006Bkk(@Nullable InputStream inputStream, @Nullable String str, @Nullable String str2) throws XmlPullParserException, IOException {
        String strK006Bkk006B006Bkk = k006Bkk006B006Bkk(inputStream, str, str2);
        if (strK006Bkk006B006Bkk != null) {
            k006B006Bk006B006Bkk(new ByteArrayInputStream(strK006Bkk006B006Bkk.getBytes(StandardCharsets.UTF_8)));
        }
    }
}