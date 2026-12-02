package p055G2;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import p003A2.C0039H;
import p003A2.InterfaceC0088p0;
import p003A2.RunnableC0045N;
import p020C2.C0445e;
import p125O4.C3273F2;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p169T7.AbstractC4587d;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4689h;
import p172U1.C4700m0;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4649D0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p199X1.C5611A;
import p199X1.C5612B;
import p199X1.RunnableC5629l;
import p262e2.C6939f;
import p271f3.AbstractC7166j;
import p279g2.C7405G;
import p279g2.C7436g;
import p279g2.C7438h;
import p279g2.C7469w0;
import p279g2.C7475z0;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p335m2.InterfaceC10129j;
import p379r2.AbstractC10766r;
import p379r2.AbstractC10773y;
import p379r2.C10757i;
import p379r2.C10761m;
import p379r2.C10762n;
import p379r2.C10768t;
import p379r2.InterfaceC10759k;
import p403u3.C11272S;

/* renamed from: G2.o */
/* loaded from: classes3.dex */
public final class C1230o extends AbstractC10766r {

    /* renamed from: J1 */
    public static final int[] f4221J1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: K1 */
    public static boolean f4222K1;

    /* renamed from: L1 */
    public static boolean f4223L1;

    /* renamed from: A1 */
    public int f4224A1;

    /* renamed from: B1 */
    public boolean f4225B1;

    /* renamed from: C1 */
    public int f4226C1;

    /* renamed from: D1 */
    public C1229n f4227D1;

    /* renamed from: E1 */
    public InterfaceC1198E f4228E1;

    /* renamed from: F1 */
    public long f4229F1;

    /* renamed from: G1 */
    public long f4230G1;

    /* renamed from: H1 */
    public boolean f4231H1;

    /* renamed from: I1 */
    public int f4232I1;

    /* renamed from: T0 */
    public final Context f4233T0;

    /* renamed from: U0 */
    public final boolean f4234U0;

    /* renamed from: V0 */
    public final C11272S f4235V0;

    /* renamed from: W0 */
    public final int f4236W0;

    /* renamed from: X0 */
    public final boolean f4237X0;

    /* renamed from: Y0 */
    public final C1200G f4238Y0;

    /* renamed from: Z0 */
    public final C1199F f4239Z0;

    /* renamed from: a1 */
    public final long f4240a1;

    /* renamed from: b1 */
    public final PriorityQueue f4241b1;

    /* renamed from: c1 */
    public C1228m f4242c1;

    /* renamed from: d1 */
    public boolean f4243d1;

    /* renamed from: e1 */
    public boolean f4244e1;

    /* renamed from: f1 */
    public InterfaceC1215W f4245f1;

    /* renamed from: g1 */
    public boolean f4246g1;

    /* renamed from: h1 */
    public int f4247h1;

    /* renamed from: i1 */
    public List f4248i1;

    /* renamed from: j1 */
    public Surface f4249j1;

    /* renamed from: k1 */
    public C1232q f4250k1;

    /* renamed from: l1 */
    public C5611A f4251l1;

    /* renamed from: m1 */
    public boolean f4252m1;

    /* renamed from: n1 */
    public int f4253n1;

    /* renamed from: o1 */
    public int f4254o1;

    /* renamed from: p1 */
    public long f4255p1;

    /* renamed from: q1 */
    public int f4256q1;

    /* renamed from: r1 */
    public int f4257r1;

    /* renamed from: s1 */
    public int f4258s1;

    /* renamed from: t1 */
    public C7475z0 f4259t1;

    /* renamed from: u1 */
    public boolean f4260u1;

    /* renamed from: v1 */
    public long f4261v1;

    /* renamed from: w1 */
    public int f4262w1;

    /* renamed from: x1 */
    public long f4263x1;

    /* renamed from: y1 */
    public C4657H0 f4264y1;

    /* renamed from: z1 */
    public C4657H0 f4265z1;

    public C1230o(C1227l c1227l) {
        super(2, c1227l.f4210c, c1227l.f4212e, 30.0f);
        Context applicationContext = c1227l.f4208a.getApplicationContext();
        this.f4233T0 = applicationContext;
        this.f4236W0 = c1227l.f4215h;
        this.f4245f1 = null;
        this.f4235V0 = new C11272S(c1227l.f4213f, c1227l.f4214g);
        this.f4234U0 = this.f4245f1 == null;
        this.f4238Y0 = new C1200G(applicationContext, this, c1227l.f4211d);
        this.f4239Z0 = new C1199F();
        this.f4237X0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f4251l1 = C5611A.f22432c;
        this.f4253n1 = 1;
        this.f4254o1 = 0;
        this.f4264y1 = C4657H0.f18078d;
        this.f4226C1 = 0;
        this.f4265z1 = null;
        this.f4224A1 = -1000;
        this.f4229F1 = -9223372036854775807L;
        this.f4230G1 = -9223372036854775807L;
        this.f4241b1 = new PriorityQueue();
        this.f4240a1 = -9223372036854775807L;
        this.f4259t1 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0751, code lost:
    
        if (r14.equals("A10-70L") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x08b9, code lost:
    
        if (r1.equals("JSN-L21") == false) goto L662;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f A[FALL_THROUGH] */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2572O0(String str) {
        char c6;
        char c8;
        char c9 = 26;
        boolean z8 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C1230o.class) {
            try {
                if (!f4222K1) {
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 <= 28) {
                        String str2 = Build.DEVICE;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1339091551:
                                if (str2.equals("dangal")) {
                                    c8 = 0;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -1220081023:
                                if (str2.equals("dangalFHD")) {
                                    c8 = 1;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -1220066608:
                                if (str2.equals("dangalUHD")) {
                                    c8 = 2;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -1012436106:
                                if (str2.equals("oneday")) {
                                    c8 = 3;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -760312546:
                                if (str2.equals("aquaman")) {
                                    c8 = 4;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case -64886864:
                                if (str2.equals("magnolia")) {
                                    c8 = 5;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 3415681:
                                if (str2.equals("once")) {
                                    c8 = 6;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            case 825323514:
                                if (str2.equals("machuca")) {
                                    c8 = 7;
                                    break;
                                }
                                c8 = 65535;
                                break;
                            default:
                                c8 = 65535;
                                break;
                        }
                        switch (c8) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                z8 = true;
                                break;
                        }
                        f4223L1 = z8;
                        f4222K1 = true;
                    }
                    if (i8 > 27 || !"HWEML".equals(Build.DEVICE)) {
                        String str3 = Build.MODEL;
                        str3.getClass();
                        switch (str3.hashCode()) {
                            case -349662828:
                                if (str3.equals("AFTJMST12")) {
                                    c6 = 0;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case -321033677:
                                if (str3.equals("AFTKMST12")) {
                                    c6 = 1;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 2006354:
                                if (str3.equals("AFTA")) {
                                    c6 = 2;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 2006367:
                                if (str3.equals("AFTN")) {
                                    c6 = 3;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 2006371:
                                if (str3.equals("AFTR")) {
                                    c6 = 4;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 1785421873:
                                if (str3.equals("AFTEU011")) {
                                    c6 = 5;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 1785421876:
                                if (str3.equals("AFTEU014")) {
                                    c6 = 6;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 1798172390:
                                if (str3.equals("AFTSO001")) {
                                    c6 = 7;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 2119412532:
                                if (str3.equals("AFTEUFF014")) {
                                    c6 = '\b';
                                    break;
                                }
                                c6 = 65535;
                                break;
                            default:
                                c6 = 65535;
                                break;
                        }
                        switch (c6) {
                            default:
                                if (i8 <= 26) {
                                    String str4 = Build.DEVICE;
                                    str4.getClass();
                                    switch (str4.hashCode()) {
                                        case -2144781245:
                                            if (str4.equals("GIONEE_SWW1609")) {
                                                c9 = 0;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2144781185:
                                            if (str4.equals("GIONEE_SWW1627")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2144781160:
                                            if (str4.equals("GIONEE_SWW1631")) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2097309513:
                                            if (str4.equals("K50a40")) {
                                                c9 = 3;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2022874474:
                                            if (str4.equals("CP8676_I02")) {
                                                c9 = 4;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1978993182:
                                            if (str4.equals("NX541J")) {
                                                c9 = 5;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1978990237:
                                            if (str4.equals("NX573J")) {
                                                c9 = 6;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688988:
                                            if (str4.equals("PGN528")) {
                                                c9 = 7;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688066:
                                            if (str4.equals("PGN610")) {
                                                c9 = '\b';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688065:
                                            if (str4.equals("PGN611")) {
                                                c9 = '\t';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1931988508:
                                            if (str4.equals("AquaPowerM")) {
                                                c9 = '\n';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1885099851:
                                            if (str4.equals("RAIJIN")) {
                                                c9 = 11;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1696512866:
                                            if (str4.equals("XT1663")) {
                                                c9 = '\f';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1680025915:
                                            if (str4.equals("ComioS1")) {
                                                c9 = '\r';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1615810839:
                                            if (str4.equals("Phantom6")) {
                                                c9 = 14;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1600724499:
                                            if (str4.equals("pacificrim")) {
                                                c9 = 15;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1554255044:
                                            if (str4.equals("vernee_M5")) {
                                                c9 = 16;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772737:
                                            if (str4.equals("panell_dl")) {
                                                c9 = 17;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772730:
                                            if (str4.equals("panell_ds")) {
                                                c9 = 18;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772729:
                                            if (str4.equals("panell_dt")) {
                                                c9 = 19;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1320080169:
                                            if (str4.equals("GiONEE_GBL7319")) {
                                                c9 = 20;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1217592143:
                                            if (str4.equals("BRAVIA_ATV2")) {
                                                c9 = 21;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1180384755:
                                            if (str4.equals("iris60")) {
                                                c9 = 22;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1139198265:
                                            if (str4.equals("Slate_Pro")) {
                                                c9 = 23;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1052835013:
                                            if (str4.equals("namath")) {
                                                c9 = 24;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -993250464:
                                            if (str4.equals("A10-70F")) {
                                                c9 = 25;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -993250458:
                                            break;
                                        case -965403638:
                                            if (str4.equals("s905x018")) {
                                                c9 = 27;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -958336948:
                                            if (str4.equals("ELUGA_Ray_X")) {
                                                c9 = 28;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -879245230:
                                            if (str4.equals("tcl_eu")) {
                                                c9 = 29;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -842500323:
                                            if (str4.equals("nicklaus_f")) {
                                                c9 = 30;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -821392978:
                                            if (str4.equals("A7000-a")) {
                                                c9 = 31;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -797483286:
                                            if (str4.equals("SVP-DTV15")) {
                                                c9 = ' ';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -794946968:
                                            if (str4.equals("watson")) {
                                                c9 = '!';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -788334647:
                                            if (str4.equals("whyred")) {
                                                c9 = '\"';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -782144577:
                                            if (str4.equals("OnePlus5T")) {
                                                c9 = '#';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -575125681:
                                            if (str4.equals("GiONEE_CBL7513")) {
                                                c9 = '$';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -521118391:
                                            if (str4.equals("GIONEE_GBL7360")) {
                                                c9 = '%';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -430914369:
                                            if (str4.equals("Pixi4-7_3G")) {
                                                c9 = '&';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -290434366:
                                            if (str4.equals("taido_row")) {
                                                c9 = '\'';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -282781963:
                                            if (str4.equals("BLACK-1X")) {
                                                c9 = '(';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -277133239:
                                            if (str4.equals("Z12_PRO")) {
                                                c9 = ')';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -173639913:
                                            if (str4.equals("ELUGA_A3_Pro")) {
                                                c9 = '*';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -56598463:
                                            if (str4.equals("woods_fn")) {
                                                c9 = '+';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2126:
                                            if (str4.equals("C1")) {
                                                c9 = ',';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2564:
                                            if (str4.equals("Q5")) {
                                                c9 = '-';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2715:
                                            if (str4.equals("V1")) {
                                                c9 = '.';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2719:
                                            if (str4.equals("V5")) {
                                                c9 = '/';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3091:
                                            if (str4.equals("b5")) {
                                                c9 = '0';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3483:
                                            if (str4.equals("mh")) {
                                                c9 = '1';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 73405:
                                            if (str4.equals("JGZ")) {
                                                c9 = '2';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 75537:
                                            if (str4.equals("M04")) {
                                                c9 = '3';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 75739:
                                            if (str4.equals("M5c")) {
                                                c9 = '4';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76779:
                                            if (str4.equals("MX6")) {
                                                c9 = '5';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 78669:
                                            if (str4.equals("P85")) {
                                                c9 = '6';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 79305:
                                            if (str4.equals("PLE")) {
                                                c9 = '7';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 80618:
                                            if (str4.equals("QX1")) {
                                                c9 = '8';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 88274:
                                            if (str4.equals("Z80")) {
                                                c9 = '9';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98846:
                                            if (str4.equals("cv1")) {
                                                c9 = ':';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98848:
                                            if (str4.equals("cv3")) {
                                                c9 = ';';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 99329:
                                            if (str4.equals("deb")) {
                                                c9 = '<';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 101481:
                                            if (str4.equals("flo")) {
                                                c9 = '=';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1513190:
                                            if (str4.equals("1601")) {
                                                c9 = '>';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1514184:
                                            if (str4.equals("1713")) {
                                                c9 = '?';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1514185:
                                            if (str4.equals("1714")) {
                                                c9 = '@';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133089:
                                            if (str4.equals("F01H")) {
                                                c9 = 'A';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133091:
                                            if (str4.equals("F01J")) {
                                                c9 = 'B';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133120:
                                            if (str4.equals("F02H")) {
                                                c9 = 'C';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133151:
                                            if (str4.equals("F03H")) {
                                                c9 = 'D';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133182:
                                            if (str4.equals("F04H")) {
                                                c9 = 'E';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133184:
                                            if (str4.equals("F04J")) {
                                                c9 = 'F';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2436959:
                                            if (str4.equals("P681")) {
                                                c9 = 'G';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2463773:
                                            if (str4.equals("Q350")) {
                                                c9 = 'H';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2464648:
                                            if (str4.equals("Q427")) {
                                                c9 = 'I';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2689555:
                                            if (str4.equals("XE2X")) {
                                                c9 = 'J';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3154429:
                                            if (str4.equals("fugu")) {
                                                c9 = 'K';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3284551:
                                            if (str4.equals("kate")) {
                                                c9 = 'L';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3351335:
                                            if (str4.equals("mido")) {
                                                c9 = 'M';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3386211:
                                            if (str4.equals("p212")) {
                                                c9 = 'N';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 41325051:
                                            if (str4.equals("MEIZU_M5")) {
                                                c9 = 'O';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 51349633:
                                            if (str4.equals("601LV")) {
                                                c9 = 'P';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 51350594:
                                            if (str4.equals("602LV")) {
                                                c9 = 'Q';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 55178625:
                                            if (str4.equals("Aura_Note_2")) {
                                                c9 = 'R';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 61542055:
                                            if (str4.equals("A1601")) {
                                                c9 = 'S';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 65355429:
                                            if (str4.equals("E5643")) {
                                                c9 = 'T';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214468:
                                            if (str4.equals("F3111")) {
                                                c9 = 'U';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214470:
                                            if (str4.equals("F3113")) {
                                                c9 = 'V';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214473:
                                            if (str4.equals("F3116")) {
                                                c9 = 'W';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215429:
                                            if (str4.equals("F3211")) {
                                                c9 = 'X';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215431:
                                            if (str4.equals("F3213")) {
                                                c9 = 'Y';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215433:
                                            if (str4.equals("F3215")) {
                                                c9 = 'Z';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66216390:
                                            if (str4.equals("F3311")) {
                                                c9 = '[';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76402249:
                                            if (str4.equals("PRO7S")) {
                                                c9 = '\\';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76404105:
                                            if (str4.equals("Q4260")) {
                                                c9 = ']';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76404911:
                                            if (str4.equals("Q4310")) {
                                                c9 = '^';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 80963634:
                                            if (str4.equals("V23GB")) {
                                                c9 = '_';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 82882791:
                                            if (str4.equals("X3_HK")) {
                                                c9 = '`';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98715550:
                                            if (str4.equals("i9031")) {
                                                c9 = 'a';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 101370885:
                                            if (str4.equals("l5460")) {
                                                c9 = 'b';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 102844228:
                                            if (str4.equals("le_x6")) {
                                                c9 = 'c';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 165221241:
                                            if (str4.equals("A2016a40")) {
                                                c9 = 'd';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 182191441:
                                            if (str4.equals("CPY83_I00")) {
                                                c9 = 'e';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 245388979:
                                            if (str4.equals("marino_f")) {
                                                c9 = 'f';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 287431619:
                                            if (str4.equals("griffin")) {
                                                c9 = 'g';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 307593612:
                                            if (str4.equals("A7010a48")) {
                                                c9 = 'h';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 308517133:
                                            if (str4.equals("A7020a48")) {
                                                c9 = 'i';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316215098:
                                            if (str4.equals("TB3-730F")) {
                                                c9 = 'j';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316215116:
                                            if (str4.equals("TB3-730X")) {
                                                c9 = 'k';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316246811:
                                            if (str4.equals("TB3-850F")) {
                                                c9 = 'l';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316246818:
                                            if (str4.equals("TB3-850M")) {
                                                c9 = 'm';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 407160593:
                                            if (str4.equals("Pixi5-10_4G")) {
                                                c9 = 'n';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 507412548:
                                            if (str4.equals("QM16XE_U")) {
                                                c9 = 'o';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 793982701:
                                            if (str4.equals("GIONEE_WBL5708")) {
                                                c9 = 'p';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 794038622:
                                            if (str4.equals("GIONEE_WBL7365")) {
                                                c9 = 'q';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 794040393:
                                            if (str4.equals("GIONEE_WBL7519")) {
                                                c9 = 'r';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 835649806:
                                            if (str4.equals("manning")) {
                                                c9 = 's';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 917340916:
                                            if (str4.equals("A7000plus")) {
                                                c9 = 't';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 958008161:
                                            if (str4.equals("j2xlteins")) {
                                                c9 = 'u';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1060579533:
                                            if (str4.equals("panell_d")) {
                                                c9 = 'v';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1150207623:
                                            if (str4.equals("LS-5017")) {
                                                c9 = 'w';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1176899427:
                                            if (str4.equals("itel_S41")) {
                                                c9 = 'x';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1280332038:
                                            if (str4.equals("hwALE-H")) {
                                                c9 = 'y';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1306947716:
                                            if (str4.equals("EverStar_S")) {
                                                c9 = 'z';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1349174697:
                                            if (str4.equals("htc_e56ml_dtul")) {
                                                c9 = '{';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1522194893:
                                            if (str4.equals("woods_f")) {
                                                c9 = '|';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1691543273:
                                            if (str4.equals("CPH1609")) {
                                                c9 = '}';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1691544261:
                                            if (str4.equals("CPH1715")) {
                                                c9 = '~';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1709443163:
                                            if (str4.equals("iball8735_9806")) {
                                                c9 = 127;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1865889110:
                                            if (str4.equals("santoni")) {
                                                c9 = 128;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1906253259:
                                            if (str4.equals("PB2-670M")) {
                                                c9 = 129;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1977196784:
                                            if (str4.equals("Infinix-X572")) {
                                                c9 = 130;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2006372676:
                                            if (str4.equals("BRAVIA_ATV3_4K")) {
                                                c9 = 131;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2019281702:
                                            if (str4.equals("DM-01K")) {
                                                c9 = 132;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2029784656:
                                            if (str4.equals("HWBLN-H")) {
                                                c9 = 133;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2030379515:
                                            if (str4.equals("HWCAM-H")) {
                                                c9 = 134;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2033393791:
                                            if (str4.equals("ASUS_X00AD_2")) {
                                                c9 = 135;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2047190025:
                                            if (str4.equals("ELUGA_Note")) {
                                                c9 = 136;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2047252157:
                                            if (str4.equals("ELUGA_Prim")) {
                                                c9 = 137;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2048319463:
                                            if (str4.equals("HWVNS-H")) {
                                                c9 = 138;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2048855701:
                                            if (str4.equals("HWWAS-H")) {
                                                c9 = 139;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        default:
                                            c9 = 65535;
                                            break;
                                    }
                                    switch (c9) {
                                    }
                                }
                                break;
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case '\b':
                                break;
                        }
                        f4223L1 = z8;
                        f4222K1 = true;
                    }
                    z8 = true;
                    f4223L1 = z8;
                    f4222K1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4223L1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007b, code lost:
    
        if (r10.equals("video/hevc") == false) goto L23;
     */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m2573P0(C10762n c10762n, C4711s c4711s) {
        int i8;
        char c6 = 2;
        int i9 = c4711s.f18571u;
        if (i9 != -1 && (i8 = c4711s.f18572v) != -1) {
            String str = c4711s.f18564n;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                HashMap hashMap = AbstractC10773y.f45847a;
                Pair m9368c = AbstractC5623f.m9368c(c4711s);
                if (m9368c != null) {
                    int intValue = ((Integer) m9368c.first).intValue();
                    if (intValue == 512 || intValue == 1 || intValue == 2) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = "video/hevc";
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1662735862:
                    if (str.equals("video/av01")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1662541442:
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i9 * i8) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i9 * i8) * 3) / 4);
                case 4:
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c10762n.f45759f)))) {
                        return ((AbstractC5617G.m9292f(i8, 16) * AbstractC5617G.m9292f(i9, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i9 * i8) * 3) / 8;
            }
        }
        return -1;
    }

    /* renamed from: Q0 */
    public static List m2574Q0(Context context, C10757i c10757i, C4711s c4711s, boolean z8, boolean z9) {
        List m17330d;
        String str = c4711s.f18564n;
        if (str == null) {
            return C8354n0.f35980q;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !AbstractC4587d.m7647i(context)) {
            String m17328b = AbstractC10773y.m17328b(c4711s);
            if (m17328b == null) {
                m17330d = C8354n0.f35980q;
            } else {
                c10757i.getClass();
                m17330d = AbstractC10773y.m17330d(m17328b, z8, z9);
            }
            if (!m17330d.isEmpty()) {
                return m17330d;
            }
        }
        return AbstractC10773y.m17332f(c10757i, c4711s, z8, z9);
    }

    /* renamed from: R0 */
    public static int m2575R0(C10762n c10762n, C4711s c4711s) {
        if (c4711s.f18565o == -1) {
            return m2573P0(c10762n, c4711s);
        }
        List list = c4711s.f18567q;
        int size = list.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i8 += ((byte[]) list.get(i9)).length;
        }
        return c4711s.f18565o + i8;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: B0 */
    public final void mo2576B0() {
        super.mo2576B0();
        this.f4241b1.clear();
        this.f4258s1 = 0;
        this.f4232I1 = 0;
        this.f4260u1 = false;
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: F */
    public final void mo2577F(float f8, float f9) {
        super.mo2577F(f8, f9);
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            interfaceC1215W.mo2500e(f8);
        } else {
            this.f4238Y0.m2449i(f8);
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: F0 */
    public final boolean mo2578F0(C6939f c6939f) {
        boolean z8 = false;
        if (!m2592U0(c6939f)) {
            boolean z9 = c6939f.f27788s < this.f30592x;
            if (z9 && !c6939f.m9532d(268435456)) {
                if (c6939f.m9532d(67108864)) {
                    c6939f.mo12234f();
                    z8 = true;
                }
                if (z8) {
                    if (z9) {
                        this.f45793K0.f30610d++;
                    } else {
                        this.f4241b1.add(Long.valueOf(c6939f.f27788s));
                        this.f4232I1++;
                    }
                }
                return z8;
            }
        }
        return false;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: G0 */
    public final boolean mo2579G0() {
        C4711s c4711s = this.f45815Z;
        if (this.f4259t1 == null || this.f4260u1 || this.f4225B1) {
            return true;
        }
        return (c4711s != null && c4711s.f18566p > 0) || this.f45803P0 || this.f45781E0 != -9223372036854775807L;
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        C11272S c11272s = this.f4235V0;
        this.f4265z1 = null;
        this.f4230G1 = -9223372036854775807L;
        m2594W0();
        this.f4252m1 = false;
        this.f4227D1 = null;
        this.f4260u1 = true;
        try {
            super.mo1086H();
            C7436g c7436g = this.f45793K0;
            c11272s.getClass();
            synchronized (c7436g) {
            }
            Handler handler = (Handler) c11272s.f47926n;
            if (handler != null) {
                handler.post(new RunnableC1210Q(c11272s, c7436g, 1));
            }
            c11272s.m18516W(C4657H0.f18078d);
        } catch (Throwable th) {
            c11272s.m18499D(this.f45793K0);
            c11272s.m18516W(C4657H0.f18078d);
            throw th;
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: H0 */
    public final boolean mo2580H0(C10762n c10762n) {
        return m2591T0(c10762n);
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: I */
    public final void mo2581I(boolean z8, boolean z9) {
        InterfaceC1215W interfaceC1215W;
        this.f45793K0 = new C7436g();
        C7469w0 c7469w0 = this.f30584p;
        c7469w0.getClass();
        boolean z10 = c7469w0.f30768b;
        AbstractC3489c.m6426F((z10 && this.f4226C1 == 0) ? false : true);
        if (this.f4225B1 != z10) {
            this.f4225B1 = z10;
            m17298y0();
        }
        C7436g c7436g = this.f45793K0;
        C11272S c11272s = this.f4235V0;
        Handler handler = (Handler) c11272s.f47926n;
        if (handler != null) {
            handler.post(new RunnableC1210Q(c11272s, c7436g, 0));
        }
        boolean z11 = this.f4246g1;
        C1200G c1200g = this.f4238Y0;
        if (!z11) {
            if (this.f4248i1 != null && this.f4245f1 == null) {
                C1235t c1235t = new C1235t(this.f4233T0, c1200g);
                c1235t.f4279m = true;
                C5612B c5612b = this.f30587s;
                c5612b.getClass();
                c1235t.f4284r = c5612b;
                AbstractC3489c.m6426F(!c1235t.f4280n);
                if (((C1194A) c1235t.f4283q) == null) {
                    c1235t.f4283q = new C1194A();
                }
                C1196C c1196c = new C1196C(c1235t);
                c1235t.f4280n = true;
                c1196c.f4105x = 1;
                SparseArray sparseArray = c1196c.f4084c;
                if (AbstractC5617G.m9302k(sparseArray, 0)) {
                    interfaceC1215W = (InterfaceC1215W) sparseArray.get(0);
                } else {
                    C1238w c1238w = new C1238w(c1196c, c1196c.f4082a);
                    c1196c.f4089h.add(c1238w);
                    sparseArray.put(0, c1238w);
                    interfaceC1215W = c1238w;
                }
                this.f4245f1 = interfaceC1215W;
            }
            this.f4246g1 = true;
        }
        InterfaceC1215W interfaceC1215W2 = this.f4245f1;
        if (interfaceC1215W2 == null) {
            C5612B c5612b2 = this.f30587s;
            c5612b2.getClass();
            c1200g.f4120l = c5612b2;
            c1200g.m2446f(!z9 ? 1 : 0);
            return;
        }
        interfaceC1215W2.mo2516u(new C0445e(8, this));
        InterfaceC1198E interfaceC1198E = this.f4228E1;
        if (interfaceC1198E != null) {
            this.f4245f1.mo2508m(interfaceC1198E);
        }
        if (this.f4249j1 != null && !this.f4251l1.equals(C5611A.f22432c)) {
            this.f4245f1.mo2521z(this.f4249j1, this.f4251l1);
        }
        this.f4245f1.mo2520y(this.f4254o1);
        this.f4245f1.mo2500e(this.f45812W);
        List list = this.f4248i1;
        if (list != null) {
            this.f4245f1.mo2510o(list);
        }
        this.f4247h1 = !z9 ? 1 : 0;
        this.f45801O0 = true;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: I0 */
    public final boolean mo2582I0() {
        C10762n c10762n = this.f45821f0;
        if (this.f4245f1 != null && c10762n != null) {
            String str = c10762n.f45754a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.mo2582I0();
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null && !z8) {
            interfaceC1215W.mo2509n(true);
        }
        super.mo1087J(j8, z8);
        InterfaceC1215W interfaceC1215W2 = this.f4245f1;
        C1200G c1200g = this.f4238Y0;
        if (interfaceC1215W2 == null) {
            C1205L c1205l = c1200g.f4110b;
            c1205l.f4146m = 0L;
            c1205l.f4149p = -1L;
            c1205l.f4147n = -1L;
            c1200g.f4116h = -9223372036854775807L;
            c1200g.f4114f = -9223372036854775807L;
            c1200g.f4113e = Math.min(c1200g.f4113e, 1);
            c1200g.f4117i = -9223372036854775807L;
        }
        if (z8) {
            InterfaceC1215W interfaceC1215W3 = this.f4245f1;
            if (interfaceC1215W3 != null) {
                interfaceC1215W3.mo2513r(false);
            } else {
                c1200g.m2443c(false);
            }
        }
        m2594W0();
        this.f4257r1 = 0;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: K */
    public final void mo2583K() {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W == null || !this.f4234U0) {
            return;
        }
        interfaceC1215W.mo2499a();
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: K0 */
    public final int mo2584K0(C10757i c10757i, C4711s c4711s) {
        boolean z8;
        int i8 = 2;
        int i9 = 1;
        int i10 = 0;
        if (!AbstractC4668T.m7741p(c4711s.f18564n)) {
            return AbstractC7166j.m12515i(0, 0, 0, 0);
        }
        boolean z9 = c4711s.f18568r != null;
        Context context = this.f4233T0;
        List m2574Q0 = m2574Q0(context, c10757i, c4711s, z9, false);
        if (z9 && m2574Q0.isEmpty()) {
            m2574Q0 = m2574Q0(context, c10757i, c4711s, false, false);
        }
        if (m2574Q0.isEmpty()) {
            return AbstractC7166j.m12515i(1, 0, 0, 0);
        }
        int i11 = c4711s.f18549O;
        if (i11 != 0 && i11 != 2) {
            return AbstractC7166j.m12515i(2, 0, 0, 0);
        }
        C10762n c10762n = (C10762n) m2574Q0.get(0);
        boolean m17259e = c10762n.m17259e(c4711s);
        if (!m17259e) {
            for (int i12 = 1; i12 < m2574Q0.size(); i12++) {
                C10762n c10762n2 = (C10762n) m2574Q0.get(i12);
                if (c10762n2.m17259e(c4711s)) {
                    c10762n = c10762n2;
                    z8 = false;
                    m17259e = true;
                    break;
                }
            }
        }
        z8 = true;
        int i13 = m17259e ? 4 : 3;
        int i14 = c10762n.m17260f(c4711s) ? 16 : 8;
        int i15 = c10762n.f45760g ? 64 : 0;
        int i16 = z8 ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(c4711s.f18564n) && !AbstractC4587d.m7647i(context)) {
            i16 = 256;
        }
        if (m17259e) {
            List m2574Q02 = m2574Q0(context, c10757i, c4711s, z9, true);
            if (!m2574Q02.isEmpty()) {
                HashMap hashMap = AbstractC10773y.f45847a;
                ArrayList arrayList = new ArrayList(m2574Q02);
                Collections.sort(arrayList, new C3273F2(i8, new C10768t(i9, c4711s)));
                C10762n c10762n3 = (C10762n) arrayList.get(0);
                if (c10762n3.m17259e(c4711s) && c10762n3.m17260f(c4711s)) {
                    i10 = 32;
                }
            }
        }
        return i13 | i14 | i10 | i15 | i16;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: L */
    public final void mo2585L() {
        try {
            try {
                this.f45835t0 = false;
                m17278A0();
                m17298y0();
                InterfaceC10129j interfaceC10129j = this.f45808S;
                if (interfaceC10129j != null) {
                    interfaceC10129j.mo16198e(null);
                }
                this.f45808S = null;
            } catch (Throwable th) {
                InterfaceC10129j interfaceC10129j2 = this.f45808S;
                if (interfaceC10129j2 != null) {
                    interfaceC10129j2.mo16198e(null);
                }
                this.f45808S = null;
                throw th;
            }
        } finally {
            this.f4246g1 = false;
            this.f4229F1 = -9223372036854775807L;
            C1232q c1232q = this.f4250k1;
            if (c1232q != null) {
                c1232q.release();
                this.f4250k1 = null;
            }
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: M */
    public final void mo2586M() {
        this.f4256q1 = 0;
        this.f30587s.getClass();
        this.f4255p1 = SystemClock.elapsedRealtime();
        this.f4261v1 = 0L;
        this.f4262w1 = 0;
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            interfaceC1215W.mo2515t();
        } else {
            this.f4238Y0.m2444d();
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: N */
    public final void mo2587N() {
        m2593V0();
        int i8 = this.f4262w1;
        if (i8 != 0) {
            long j8 = this.f4261v1;
            C11272S c11272s = this.f4235V0;
            Handler handler = (Handler) c11272s.f47926n;
            if (handler != null) {
                handler.post(new RunnableC1209P(c11272s, j8, i8));
            }
            this.f4261v1 = 0L;
            this.f4262w1 = 0;
        }
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            interfaceC1215W.mo2511p();
        } else {
            this.f4238Y0.m2445e();
        }
    }

    @Override // p379r2.AbstractC10766r, p279g2.AbstractC7434f
    /* renamed from: O */
    public final void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        super.mo1088O(c4711sArr, j8, j9, c0039h);
        AbstractC4706p0 abstractC4706p0 = this.f30578B;
        if (abstractC4706p0.m7797p()) {
            this.f4230G1 = -9223372036854775807L;
            return;
        }
        c0039h.getClass();
        this.f4230G1 = abstractC4706p0.mo7793g(c0039h.f77a, new C4700m0()).f18398d;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: S */
    public final C7438h mo2588S(C10762n c10762n, C4711s c4711s, C4711s c4711s2) {
        C7438h m17256b = c10762n.m17256b(c4711s, c4711s2);
        C1228m c1228m = this.f4242c1;
        c1228m.getClass();
        int i8 = c4711s2.f18571u;
        int i9 = c1228m.f4216a;
        int i10 = m17256b.f30624e;
        if (i8 > i9 || c4711s2.f18572v > c1228m.f4217b) {
            i10 |= 256;
        }
        if (m2575R0(c10762n, c4711s2) > c1228m.f4218c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C7438h(c10762n.f45754a, c4711s, c4711s2, i11 != 0 ? 0 : m17256b.f30623d, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0059  */
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface m2589S0(C10762n c10762n) {
        boolean z8;
        HandlerThreadC1231p handlerThreadC1231p;
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            return interfaceC1215W.mo2502g();
        }
        Surface surface = this.f4249j1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && c10762n.f45761h) {
            return null;
        }
        AbstractC3489c.m6426F(m2599a1(c10762n));
        C1232q c1232q = this.f4250k1;
        if (c1232q != null && c1232q.f4273m != c10762n.f45759f && c1232q != null) {
            c1232q.release();
            this.f4250k1 = null;
        }
        if (this.f4250k1 == null) {
            Context context = this.f4233T0;
            boolean z9 = c10762n.f45759f;
            boolean z10 = false;
            if (!z9) {
                int i8 = C1232q.f4271p;
            } else if (!C1232q.m2624b(context)) {
                z8 = false;
                AbstractC3489c.m6426F(z8);
                handlerThreadC1231p = new HandlerThreadC1231p("ExoPlayer:PlaceholderSurface");
                int i9 = !z9 ? C1232q.f4271p : 0;
                handlerThreadC1231p.start();
                Handler handler = new Handler(handlerThreadC1231p.getLooper(), handlerThreadC1231p);
                handlerThreadC1231p.f4267n = handler;
                handlerThreadC1231p.f4266m = new RunnableC5629l(handler);
                synchronized (handlerThreadC1231p) {
                    handlerThreadC1231p.f4267n.obtainMessage(1, i9, 0).sendToTarget();
                    while (handlerThreadC1231p.f4270q == null && handlerThreadC1231p.f4269p == null && handlerThreadC1231p.f4268o == null) {
                        try {
                            handlerThreadC1231p.wait();
                        } catch (InterruptedException unused) {
                            z10 = true;
                        }
                    }
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                RuntimeException runtimeException = handlerThreadC1231p.f4269p;
                if (runtimeException != null) {
                    throw runtimeException;
                }
                Error error = handlerThreadC1231p.f4268o;
                if (error != null) {
                    throw error;
                }
                C1232q c1232q2 = handlerThreadC1231p.f4270q;
                c1232q2.getClass();
                this.f4250k1 = c1232q2;
            }
            z8 = true;
            AbstractC3489c.m6426F(z8);
            handlerThreadC1231p = new HandlerThreadC1231p("ExoPlayer:PlaceholderSurface");
            if (!z9) {
            }
            handlerThreadC1231p.start();
            Handler handler2 = new Handler(handlerThreadC1231p.getLooper(), handlerThreadC1231p);
            handlerThreadC1231p.f4267n = handler2;
            handlerThreadC1231p.f4266m = new RunnableC5629l(handler2);
            synchronized (handlerThreadC1231p) {
            }
        }
        return this.f4250k1;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: T */
    public final C10761m mo2590T(IllegalStateException illegalStateException, C10762n c10762n) {
        Surface surface = this.f4249j1;
        C1223h c1223h = new C1223h(illegalStateException, c10762n);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return c1223h;
    }

    /* renamed from: T0 */
    public final boolean m2591T0(C10762n c10762n) {
        if (this.f4245f1 != null) {
            return true;
        }
        Surface surface = this.f4249j1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && c10762n.f45761h) || m2599a1(c10762n);
        }
        return true;
    }

    /* renamed from: U0 */
    public final boolean m2592U0(C6939f c6939f) {
        if (mo5920n() || c6939f.m9532d(536870912)) {
            return true;
        }
        long j8 = this.f4230G1;
        return j8 == -9223372036854775807L || j8 - (c6939f.f27788s - this.f45795L0.f45773c) <= 100000;
    }

    /* renamed from: V0 */
    public final void m2593V0() {
        if (this.f4256q1 > 0) {
            this.f30587s.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j8 = elapsedRealtime - this.f4255p1;
            int i8 = this.f4256q1;
            C11272S c11272s = this.f4235V0;
            Handler handler = (Handler) c11272s.f47926n;
            if (handler != null) {
                handler.post(new RunnableC1209P(c11272s, i8, j8));
            }
            this.f4256q1 = 0;
            this.f4255p1 = elapsedRealtime;
        }
    }

    /* renamed from: W0 */
    public final void m2594W0() {
        int i8;
        InterfaceC10759k interfaceC10759k;
        if (!this.f4225B1 || (i8 = Build.VERSION.SDK_INT) < 23 || (interfaceC10759k = this.f45814Y) == null) {
            return;
        }
        this.f4227D1 = new C1229n(this, interfaceC10759k);
        if (i8 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            interfaceC10759k.mo7303d(bundle);
        }
    }

    /* renamed from: X0 */
    public final void m2595X0(InterfaceC10759k interfaceC10759k, int i8, long j8) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        interfaceC10759k.mo7319w(i8, j8);
        Trace.endSection();
        this.f45793K0.f30611e++;
        this.f4257r1 = 0;
        if (this.f4245f1 == null) {
            C4657H0 c4657h0 = this.f4264y1;
            boolean equals = c4657h0.equals(C4657H0.f18078d);
            C11272S c11272s = this.f4235V0;
            if (!equals && !c4657h0.equals(this.f4265z1)) {
                this.f4265z1 = c4657h0;
                c11272s.m18516W(c4657h0);
            }
            C1200G c1200g = this.f4238Y0;
            boolean z8 = c1200g.f4113e != 3;
            c1200g.f4113e = 3;
            c1200g.f4120l.getClass();
            c1200g.f4115g = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
            if (!z8 || (surface = this.f4249j1) == null) {
                return;
            }
            Handler handler = (Handler) c11272s.f47926n;
            if (handler != null) {
                handler.post(new RunnableC1208O(c11272s, surface, SystemClock.elapsedRealtime()));
            }
            this.f4252m1 = true;
        }
    }

    /* renamed from: Y0 */
    public final void m2596Y0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.f4249j1;
        C11272S c11272s = this.f4235V0;
        if (surface2 == surface) {
            if (surface != null) {
                C4657H0 c4657h0 = this.f4265z1;
                if (c4657h0 != null) {
                    c11272s.m18516W(c4657h0);
                }
                Surface surface3 = this.f4249j1;
                if (surface3 == null || !this.f4252m1 || (handler = (Handler) c11272s.f47926n) == null) {
                    return;
                }
                handler.post(new RunnableC1208O(c11272s, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.f4249j1 = surface;
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        C1200G c1200g = this.f4238Y0;
        if (interfaceC1215W == null) {
            c1200g.m2448h(surface);
        }
        this.f4252m1 = false;
        int i8 = this.f30588t;
        InterfaceC10759k interfaceC10759k = this.f45814Y;
        if (interfaceC10759k != null && this.f4245f1 == null) {
            C10762n c10762n = this.f45821f0;
            c10762n.getClass();
            boolean m2591T0 = m2591T0(c10762n);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 < 23 || !m2591T0 || this.f4243d1) {
                m17298y0();
                m17294j0();
            } else {
                Surface m2589S0 = m2589S0(c10762n);
                if (i9 >= 23 && m2589S0 != null) {
                    interfaceC10759k.mo7314q(m2589S0);
                } else {
                    if (i9 < 35) {
                        throw new IllegalStateException();
                    }
                    interfaceC10759k.mo7312n();
                }
            }
        }
        if (surface != null) {
            C4657H0 c4657h02 = this.f4265z1;
            if (c4657h02 != null) {
                c11272s.m18516W(c4657h02);
            }
        } else {
            this.f4265z1 = null;
            InterfaceC1215W interfaceC1215W2 = this.f4245f1;
            if (interfaceC1215W2 != null) {
                interfaceC1215W2.mo2506k();
            }
        }
        if (i8 == 2) {
            InterfaceC1215W interfaceC1215W3 = this.f4245f1;
            if (interfaceC1215W3 != null) {
                interfaceC1215W3.mo2513r(true);
            } else {
                c1200g.m2443c(true);
            }
        }
        m2594W0();
    }

    /* renamed from: Z0 */
    public final boolean m2597Z0(long j8, long j9, boolean z8, boolean z9) {
        if (this.f4245f1 != null && this.f4234U0) {
            j9 -= -this.f4229F1;
        }
        if (j8 < -500000 && !z8) {
            InterfaceC0088p0 interfaceC0088p0 = this.f30589u;
            interfaceC0088p0.getClass();
            int mo180w = interfaceC0088p0.mo180w(j9 - this.f30591w);
            if (mo180w != 0) {
                PriorityQueue priorityQueue = this.f4241b1;
                if (z9) {
                    C7436g c7436g = this.f45793K0;
                    int i8 = c7436g.f30610d + mo180w;
                    c7436g.f30610d = i8;
                    c7436g.f30612f += this.f4258s1;
                    c7436g.f30610d = priorityQueue.size() + i8;
                } else {
                    this.f45793K0.f30616j++;
                    m2603c1(priorityQueue.size() + mo180w, this.f4258s1);
                }
                if (m17290Y()) {
                    m17294j0();
                }
                InterfaceC1215W interfaceC1215W = this.f4245f1;
                if (interfaceC1215W != null) {
                    interfaceC1215W.mo2509n(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: a0 */
    public final int mo2598a0(C6939f c6939f) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f4259t1 == null && !this.f4225B1) || c6939f.f27788s >= this.f30592x || m2592U0(c6939f)) ? 0 : 32;
        }
        return 0;
    }

    /* renamed from: a1 */
    public final boolean m2599a1(C10762n c10762n) {
        if (Build.VERSION.SDK_INT < 23 || this.f4225B1 || m2572O0(c10762n.f45754a)) {
            return false;
        }
        return !c10762n.f45759f || C1232q.m2624b(this.f4233T0);
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: b0 */
    public final boolean mo2600b0() {
        return this.f4225B1 && Build.VERSION.SDK_INT < 23;
    }

    /* renamed from: b1 */
    public final void m2601b1(InterfaceC10759k interfaceC10759k, int i8) {
        Trace.beginSection("skipVideoBuffer");
        interfaceC10759k.mo7306g(i8);
        Trace.endSection();
        this.f45793K0.f30612f++;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: c0 */
    public final float mo2602c0(float f8, C4711s c4711s, C4711s[] c4711sArr) {
        C10762n c10762n;
        float f9 = -1.0f;
        for (C4711s c4711s2 : c4711sArr) {
            float f10 = c4711s2.f18575y;
            if (f10 != -1.0f) {
                f9 = Math.max(f9, f10);
            }
        }
        float f11 = f9 == -1.0f ? -1.0f : f9 * f8;
        if (this.f4259t1 == null || (c10762n = this.f45821f0) == null) {
            return f11;
        }
        int i8 = c4711s.f18571u;
        float f12 = -3.4028235E38f;
        if (c10762n.f45762i) {
            float f13 = c10762n.f45765l;
            int i9 = c4711s.f18572v;
            if (f13 != -3.4028235E38f && c10762n.f45763j == i8 && c10762n.f45764k == i9) {
                f12 = f13;
            } else {
                float f14 = 1024.0f;
                if (!c10762n.m17261g(1024.0f, i8, i9)) {
                    f12 = 0.0f;
                    while (true) {
                        float f15 = f14 - f12;
                        if (Math.abs(f15) <= 5.0f) {
                            break;
                        }
                        float f16 = (f15 / 2.0f) + f12;
                        if (c10762n.m17261g(f16, i8, i9)) {
                            f12 = f16;
                        } else {
                            f14 = f16;
                        }
                    }
                } else {
                    f12 = 1024.0f;
                }
                c10762n.f45765l = f12;
                c10762n.f45763j = i8;
                c10762n.f45764k = i9;
            }
        }
        return f11 != -1.0f ? Math.max(f11, f12) : f12;
    }

    /* renamed from: c1 */
    public final void m2603c1(int i8, int i9) {
        C7436g c7436g = this.f45793K0;
        c7436g.f30614h += i8;
        int i10 = i8 + i9;
        c7436g.f30613g += i10;
        this.f4256q1 += i10;
        int i11 = this.f4257r1 + i10;
        this.f4257r1 = i11;
        c7436g.f30615i = Math.max(i11, c7436g.f30615i);
        int i12 = this.f4236W0;
        if (i12 <= 0 || this.f4256q1 < i12) {
            return;
        }
        m2593V0();
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: d0 */
    public final ArrayList mo2604d0(C10757i c10757i, C4711s c4711s, boolean z8) {
        List m2574Q0 = m2574Q0(this.f4233T0, c10757i, c4711s, z8, this.f4225B1);
        HashMap hashMap = AbstractC10773y.f45847a;
        ArrayList arrayList = new ArrayList(m2574Q0);
        Collections.sort(arrayList, new C3273F2(2, new C10768t(1, c4711s)));
        return arrayList;
    }

    /* renamed from: d1 */
    public final void m2605d1(long j8) {
        C7436g c7436g = this.f45793K0;
        c7436g.f30617k += j8;
        c7436g.f30618l++;
        this.f4261v1 += j8;
        this.f4262w1++;
    }

    @Override // p379r2.AbstractC10766r, p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        boolean mo1094e = super.mo1094e();
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            return interfaceC1215W.mo2514s(mo1094e);
        }
        if (mo1094e && (this.f45814Y == null || this.f4225B1)) {
            return true;
        }
        return this.f4238Y0.m2442b(mo1094e);
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        if (!this.f45785G0) {
            return false;
        }
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        return interfaceC1215W == null || interfaceC1215W.mo2501f();
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: f0 */
    public final C3540c mo2606f0(C10762n c10762n, C4711s c4711s, MediaCrypto mediaCrypto, float f8) {
        C4689h c4689h;
        int i8;
        C1228m c1228m;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i9;
        C4711s[] c4711sArr;
        int i10;
        boolean z8;
        int m2573P0;
        String str = c10762n.f45756c;
        C4711s[] c4711sArr2 = this.f30590v;
        c4711sArr2.getClass();
        int i11 = c4711s.f18571u;
        int m2575R0 = m2575R0(c10762n, c4711s);
        int length = c4711sArr2.length;
        float f9 = c4711s.f18575y;
        int i12 = c4711s.f18571u;
        C4689h c4689h2 = c4711s.f18538D;
        int i13 = c4711s.f18572v;
        if (length == 1) {
            if (m2575R0 != -1 && (m2573P0 = m2573P0(c10762n, c4711s)) != -1) {
                m2575R0 = Math.min((int) (m2575R0 * 1.5f), m2573P0);
            }
            c1228m = new C1228m(i11, i13, m2575R0);
            c4689h = c4689h2;
            i8 = i13;
        } else {
            int length2 = c4711sArr2.length;
            int i14 = i13;
            int i15 = 0;
            boolean z9 = false;
            while (i15 < length2) {
                C4711s c4711s2 = c4711sArr2[i15];
                int i16 = i15;
                if (c4689h2 != null && c4711s2.f18538D == null) {
                    C4709r m7810a = c4711s2.m7810a();
                    m7810a.f18456C = c4689h2;
                    c4711s2 = new C4711s(m7810a);
                }
                if (c10762n.m17256b(c4711s, c4711s2).f30623d != 0) {
                    int i17 = c4711s2.f18572v;
                    c4711sArr = c4711sArr2;
                    int i18 = c4711s2.f18571u;
                    i10 = length2;
                    z9 |= i18 == -1 || i17 == -1;
                    int max = Math.max(i11, i18);
                    i14 = Math.max(i14, i17);
                    m2575R0 = Math.max(m2575R0, m2575R0(c10762n, c4711s2));
                    i11 = max;
                } else {
                    c4711sArr = c4711sArr2;
                    i10 = length2;
                }
                i15 = i16 + 1;
                c4711sArr2 = c4711sArr;
                length2 = i10;
            }
            if (z9) {
                AbstractC5622e.m9364k("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i11 + "x" + i14);
                boolean z10 = i13 > i12;
                int i19 = z10 ? i13 : i12;
                boolean z11 = z10;
                int i20 = z10 ? i12 : i13;
                float f10 = i20 / i19;
                int[] iArr = f4221J1;
                c4689h = c4689h2;
                int i21 = 0;
                while (i21 < 9) {
                    int i22 = iArr[i21];
                    int i23 = i21;
                    int i24 = (int) (i22 * f10);
                    if (i22 <= i19 || i24 <= i20) {
                        break;
                    }
                    if (!z11) {
                        i24 = i22;
                    }
                    if (!z11) {
                        i22 = i24;
                    }
                    int i25 = i20;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = c10762n.f45757d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i9 = i19;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i9 = i19;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(AbstractC5617G.m9292f(i24, widthAlignment) * widthAlignment, AbstractC5617G.m9292f(i22, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i8 = i13;
                        if (c10762n.m17261g(f9, point.x, point.y)) {
                            break;
                        }
                    } else {
                        i8 = i13;
                    }
                    i21 = i23 + 1;
                    i13 = i8;
                    i20 = i25;
                    i19 = i9;
                }
                i8 = i13;
                point = null;
                if (point != null) {
                    i11 = Math.max(i11, point.x);
                    i14 = Math.max(i14, point.y);
                    C4709r m7810a2 = c4711s.m7810a();
                    m7810a2.f18487t = i11;
                    m7810a2.f18488u = i14;
                    m2575R0 = Math.max(m2575R0, m2573P0(c10762n, new C4711s(m7810a2)));
                    AbstractC5622e.m9364k("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i11 + "x" + i14);
                }
            } else {
                c4689h = c4689h2;
                i8 = i13;
            }
            c1228m = new C1228m(i11, i14, m2575R0);
        }
        this.f4242c1 = c1228m;
        int i26 = this.f4225B1 ? this.f4226C1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i12);
        mediaFormat.setInteger("height", i8);
        AbstractC5619b.m9327G(mediaFormat, c4711s.f18567q);
        if (f9 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f9);
        }
        AbstractC5619b.m9323C(mediaFormat, "rotation-degrees", c4711s.f18576z);
        AbstractC5619b.m9322B(mediaFormat, c4689h);
        if ("video/dolby-vision".equals(c4711s.f18564n)) {
            HashMap hashMap = AbstractC10773y.f45847a;
            Pair m9368c = AbstractC5623f.m9368c(c4711s);
            if (m9368c != null) {
                AbstractC5619b.m9323C(mediaFormat, "profile", ((Integer) m9368c.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", c1228m.f4216a);
        mediaFormat.setInteger("max-height", c1228m.f4217b);
        AbstractC5619b.m9323C(mediaFormat, "max-input-size", c1228m.f4218c);
        int i27 = Build.VERSION.SDK_INT;
        if (i27 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f8 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f8);
            }
        }
        if (this.f4237X0) {
            z8 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z8 = true;
        }
        if (i26 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z8);
            mediaFormat.setInteger("audio-session-id", i26);
        }
        if (i27 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f4224A1));
        }
        Surface m2589S0 = m2589S0(c10762n);
        if (this.f4245f1 != null && !AbstractC5617G.m9271P(this.f4233T0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new C3540c(c10762n, mediaFormat, c4711s, m2589S0, mediaCrypto, (Object) null);
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: g0 */
    public final void mo2607g0(C6939f c6939f) {
        if (this.f4244e1) {
            ByteBuffer byteBuffer = c6939f.f27789t;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b8 = byteBuffer.get();
                short s7 = byteBuffer.getShort();
                short s8 = byteBuffer.getShort();
                byte b9 = byteBuffer.get();
                byte b10 = byteBuffer.get();
                byteBuffer.position(0);
                if (b8 == -75 && s7 == 60 && s8 == 1 && b9 == 4) {
                    if (b10 == 0 || b10 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        InterfaceC10759k interfaceC10759k = this.f45814Y;
                        interfaceC10759k.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        interfaceC10759k.mo7303d(bundle);
                    }
                }
            }
        }
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p379r2.AbstractC10766r, p279g2.InterfaceC7461s0
    /* renamed from: h */
    public final void mo1096h(long j8, long j9) {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            try {
                interfaceC1215W.mo2503h(j8, j9);
            } catch (C1214V e3) {
                throw m12929G(e3, e3.f4178m, false, 7001);
            }
        }
        super.mo1096h(j8, j9);
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: l0 */
    public final boolean mo2608l0(C4711s c4711s) {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W == null || interfaceC1215W.mo2518w()) {
            return true;
        }
        try {
            return this.f4245f1.mo2507l(c4711s);
        } catch (C1214V e3) {
            throw m12929G(e3, c4711s, false, 7000);
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: m0 */
    public final void mo2609m0(Exception exc) {
        AbstractC5622e.m9358e("MediaCodecVideoRenderer", "Video codec error", exc);
        C11272S c11272s = this.f4235V0;
        Handler handler = (Handler) c11272s.f47926n;
        if (handler != null) {
            handler.post(new RunnableC0045N(c11272s, 6, exc));
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: n0 */
    public final void mo2610n0(long j8, long j9, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C11272S c11272s = this.f4235V0;
        Handler handler = (Handler) c11272s.f47926n;
        if (handler != null) {
            str2 = str;
            handler.post(new RunnableC1207N(c11272s, str2, j8, j9, 0));
        } else {
            str2 = str;
        }
        this.f4243d1 = m2572O0(str2);
        C10762n c10762n = this.f45821f0;
        c10762n.getClass();
        boolean z8 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(c10762n.f45755b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = c10762n.f45757d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i8].profile == 16384) {
                    z8 = true;
                    break;
                }
                i8++;
            }
        }
        this.f4244e1 = z8;
        m2594W0();
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: o0 */
    public final void mo2611o0(String str) {
        C11272S c11272s = this.f4235V0;
        Handler handler = (Handler) c11272s.f47926n;
        if (handler != null) {
            handler.post(new RunnableC0045N(c11272s, 7, str));
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: p0 */
    public final C7438h mo2612p0(C11272S c11272s) {
        C7438h mo2612p0 = super.mo2612p0(c11272s);
        C4711s c4711s = (C4711s) c11272s.f47927o;
        c4711s.getClass();
        C11272S c11272s2 = this.f4235V0;
        Handler handler = (Handler) c11272s2.f47926n;
        if (handler != null) {
            handler.post(new RunnableC1237v(c11272s2, c4711s, mo2612p0, 1));
        }
        return mo2612p0;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: q0 */
    public final void mo2613q0(C4711s c4711s, MediaFormat mediaFormat) {
        int integer;
        int i8;
        InterfaceC10759k interfaceC10759k = this.f45814Y;
        if (interfaceC10759k != null) {
            interfaceC10759k.mo7307h(this.f4253n1);
        }
        if (this.f4225B1) {
            i8 = c4711s.f18571u;
            integer = c4711s.f18572v;
        } else {
            mediaFormat.getClass();
            boolean z8 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z8 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z8 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i8 = integer2;
        }
        float f8 = c4711s.f18535A;
        int i9 = c4711s.f18576z;
        if (i9 == 90 || i9 == 270) {
            f8 = 1.0f / f8;
            int i10 = integer;
            integer = i8;
            i8 = i10;
        }
        this.f4264y1 = new C4657H0(f8, i8, integer);
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W == null || !this.f4231H1) {
            this.f4238Y0.m2447g(c4711s.f18575y);
        } else {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18487t = i8;
            m7810a.f18488u = integer;
            m7810a.f18493z = f8;
            C4711s c4711s2 = new C4711s(m7810a);
            int i11 = this.f4247h1;
            List list = this.f4248i1;
            if (list == null) {
                C8316O c8316o = AbstractC8318Q.f35904n;
                list = C8354n0.f35980q;
            }
            interfaceC1215W.mo2512q(i11, this.f45795L0.f45772b, c4711s2, list);
            this.f4247h1 = 2;
        }
        this.f4231H1 = false;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7455p0
    /* renamed from: s */
    public final void mo2614s(int i8, Object obj) {
        if (i8 == 1) {
            m2596Y0(obj);
            return;
        }
        if (i8 == 7) {
            obj.getClass();
            InterfaceC1198E interfaceC1198E = (InterfaceC1198E) obj;
            this.f4228E1 = interfaceC1198E;
            InterfaceC1215W interfaceC1215W = this.f4245f1;
            if (interfaceC1215W != null) {
                interfaceC1215W.mo2508m(interfaceC1198E);
                return;
            }
            return;
        }
        if (i8 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.f4226C1 != intValue) {
                this.f4226C1 = intValue;
                if (this.f4225B1) {
                    m17298y0();
                    return;
                }
                return;
            }
            return;
        }
        if (i8 == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.f4253n1 = intValue2;
            InterfaceC10759k interfaceC10759k = this.f45814Y;
            if (interfaceC10759k != null) {
                interfaceC10759k.mo7307h(intValue2);
                return;
            }
            return;
        }
        if (i8 == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.f4254o1 = intValue3;
            InterfaceC1215W interfaceC1215W2 = this.f4245f1;
            if (interfaceC1215W2 != null) {
                interfaceC1215W2.mo2520y(intValue3);
                return;
            }
            C1205L c1205l = this.f4238Y0.f4110b;
            if (c1205l.f4143j == intValue3) {
                return;
            }
            c1205l.f4143j = intValue3;
            c1205l.m2484d(true);
            return;
        }
        if (i8 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(InterfaceC4649D0.f18029a)) {
                InterfaceC1215W interfaceC1215W3 = this.f4245f1;
                if (interfaceC1215W3 == null || !interfaceC1215W3.mo2518w()) {
                    return;
                }
                this.f4245f1.mo2504i();
                return;
            }
            this.f4248i1 = list;
            InterfaceC1215W interfaceC1215W4 = this.f4245f1;
            if (interfaceC1215W4 != null) {
                interfaceC1215W4.mo2510o(list);
                return;
            }
            return;
        }
        if (i8 == 14) {
            obj.getClass();
            C5611A c5611a = (C5611A) obj;
            if (c5611a.f22433a == 0 || c5611a.f22434b == 0) {
                return;
            }
            this.f4251l1 = c5611a;
            InterfaceC1215W interfaceC1215W5 = this.f4245f1;
            if (interfaceC1215W5 != null) {
                Surface surface = this.f4249j1;
                AbstractC3489c.m6427G(surface);
                interfaceC1215W5.mo2521z(surface, c5611a);
                return;
            }
            return;
        }
        switch (i8) {
            case 16:
                obj.getClass();
                this.f4224A1 = ((Integer) obj).intValue();
                InterfaceC10759k interfaceC10759k2 = this.f45814Y;
                if (interfaceC10759k2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f4224A1));
                    interfaceC10759k2.mo7303d(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.f4249j1;
                m2596Y0(null);
                obj.getClass();
                ((C1230o) obj).mo2614s(1, surface2);
                break;
            case 18:
                boolean z8 = this.f4259t1 != null;
                C7475z0 c7475z0 = (C7475z0) obj;
                this.f4259t1 = c7475z0;
                if (z8 != (c7475z0 != null)) {
                    m17282L0(this.f45815Z);
                    break;
                }
                break;
            default:
                if (i8 == 11) {
                    C7405G c7405g = (C7405G) obj;
                    c7405g.getClass();
                    this.f45809T = c7405g;
                    break;
                }
                break;
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: s0 */
    public final void mo2615s0(long j8) {
        super.mo2615s0(j8);
        if (this.f4225B1) {
            return;
        }
        this.f4258s1--;
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: t0 */
    public final void mo2616t0() {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            interfaceC1215W.mo2505j();
            if (this.f4229F1 == -9223372036854775807L) {
                this.f4229F1 = this.f45795L0.f45772b;
            }
            this.f4245f1.mo2517v(-this.f4229F1);
        } else {
            this.f4238Y0.m2446f(2);
        }
        this.f4231H1 = true;
        m2594W0();
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: u */
    public final void mo2617u() {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W == null) {
            C1200G c1200g = this.f4238Y0;
            if (c1200g.f4113e == 0) {
                c1200g.f4113e = 1;
                return;
            }
            return;
        }
        int i8 = this.f4247h1;
        if (i8 == 0 || i8 == 1) {
            this.f4247h1 = 0;
        } else {
            interfaceC1215W.mo2519x();
        }
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: u0 */
    public final void mo2618u0(C6939f c6939f) {
        Surface surface;
        this.f4232I1 = 0;
        int mo2598a0 = mo2598a0(c6939f);
        int i8 = Build.VERSION.SDK_INT;
        if ((i8 < 34 || (mo2598a0 & 32) == 0) && !this.f4225B1) {
            this.f4258s1++;
        }
        if (i8 >= 23 || !this.f4225B1) {
            return;
        }
        long j8 = c6939f.f27788s;
        m17284N0(j8);
        C4657H0 c4657h0 = this.f4264y1;
        boolean equals = c4657h0.equals(C4657H0.f18078d);
        C11272S c11272s = this.f4235V0;
        if (!equals && !c4657h0.equals(this.f4265z1)) {
            this.f4265z1 = c4657h0;
            c11272s.m18516W(c4657h0);
        }
        this.f45793K0.f30611e++;
        C1200G c1200g = this.f4238Y0;
        boolean z8 = c1200g.f4113e != 3;
        c1200g.f4113e = 3;
        c1200g.f4120l.getClass();
        c1200g.f4115g = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
        if (z8 && (surface = this.f4249j1) != null) {
            Handler handler = (Handler) c11272s.f47926n;
            if (handler != null) {
                handler.post(new RunnableC1208O(c11272s, surface, SystemClock.elapsedRealtime()));
            }
            this.f4252m1 = true;
        }
        mo2615s0(j8);
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: w0 */
    public final boolean mo2619w0(long j8, long j9, InterfaceC10759k interfaceC10759k, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, C4711s c4711s) {
        int i11;
        interfaceC10759k.getClass();
        long j11 = j10 - this.f45795L0.f45773c;
        int i12 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f4241b1;
            Long l8 = (Long) priorityQueue.peek();
            if (l8 == null || l8.longValue() >= j10) {
                break;
            }
            i12++;
            priorityQueue.poll();
        }
        m2603c1(i12, 0);
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            if (!z8 || z9) {
                return interfaceC1215W.mo2498A(j10, new C1224i(this, interfaceC10759k, i8, j11));
            }
            m2601b1(interfaceC10759k, i8);
            return true;
        }
        int m2441a = this.f4238Y0.m2441a(j10, j8, j9, this.f45795L0.f45772b, z8, z9, this.f4239Z0);
        C1199F c1199f = this.f4239Z0;
        if (m2441a == 0) {
            this.f30587s.getClass();
            long nanoTime = System.nanoTime();
            InterfaceC1198E interfaceC1198E = this.f4228E1;
            if (interfaceC1198E != null) {
                interfaceC1198E.mo2440j(j11, nanoTime, c4711s, this.f45816a0);
            }
            m2595X0(interfaceC10759k, i8, nanoTime);
            m2605d1(c1199f.f4107a);
            return true;
        }
        if (m2441a == 1) {
            long j12 = c1199f.f4108b;
            long j13 = c1199f.f4107a;
            if (j12 == this.f4263x1) {
                m2601b1(interfaceC10759k, i8);
            } else {
                InterfaceC1198E interfaceC1198E2 = this.f4228E1;
                if (interfaceC1198E2 != null) {
                    i11 = i8;
                    interfaceC1198E2.mo2440j(j11, j12, c4711s, this.f45816a0);
                } else {
                    i11 = i8;
                }
                m2595X0(interfaceC10759k, i11, j12);
            }
            m2605d1(j13);
            this.f4263x1 = j12;
            return true;
        }
        if (m2441a == 2) {
            Trace.beginSection("dropVideoBuffer");
            interfaceC10759k.mo7306g(i8);
            Trace.endSection();
            m2603c1(0, 1);
            m2605d1(c1199f.f4107a);
            return true;
        }
        if (m2441a == 3) {
            m2601b1(interfaceC10759k, i8);
            m2605d1(c1199f.f4107a);
            return true;
        }
        if (m2441a == 4 || m2441a == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(m2441a));
    }

    @Override // p379r2.AbstractC10766r
    /* renamed from: z0 */
    public final void mo2620z0() {
        InterfaceC1215W interfaceC1215W = this.f4245f1;
        if (interfaceC1215W != null) {
            interfaceC1215W.mo2505j();
        }
    }
}
