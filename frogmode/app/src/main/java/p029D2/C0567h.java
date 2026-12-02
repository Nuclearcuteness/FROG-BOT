package p029D2;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import p172U1.C4681d;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p292h6.InterfaceC7619e;
import p304j$.util.Objects;

/* renamed from: D2.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0567h implements InterfaceC7619e {

    /* renamed from: m */
    public final /* synthetic */ C0580u f1983m;

    /* renamed from: n */
    public final /* synthetic */ C0572m f1984n;

    public /* synthetic */ C0567h(C0580u c0580u, C0572m c0572m) {
        this.f1983m = c0580u;
        this.f1984n = c0572m;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r9.f2048m != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    @Override // p292h6.InterfaceC7619e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        int i8;
        C0575p c0575p;
        boolean isAvailable;
        boolean isEnabled;
        boolean canBeSpatialized;
        char c6;
        C4711s c4711s = (C4711s) obj;
        C0580u c0580u = this.f1983m;
        if (this.f1984n.f2042s0 && (((bool = c0580u.f2091j) == null || !bool.booleanValue()) && (i8 = c4711s.f18540F) != -1 && i8 > 2)) {
            String str = c4711s.f18564n;
            if (str != null) {
                switch (str.hashCode()) {
                    case -2123537834:
                        if (str.equals("audio/eac3-joc")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187078296:
                        if (str.equals("audio/ac3")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 187078297:
                        if (str.equals("audio/ac4")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1504578661:
                        if (str.equals("audio/eac3")) {
                            c6 = 3;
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
                    case 2:
                    case 3:
                        if (Build.VERSION.SDK_INT >= 32) {
                            C0575p c0575p2 = c0580u.f2089h;
                            if (c0575p2 != null) {
                                break;
                            }
                        }
                        break;
                    default:
                        if (Build.VERSION.SDK_INT >= 32 && (c0575p = c0580u.f2089h) != null && c0575p.f2048m) {
                            Spatializer spatializer = (Spatializer) c0575p.f2049n;
                            spatializer.getClass();
                            isAvailable = AbstractC0573n.m1408c(spatializer).isAvailable();
                            if (isAvailable) {
                                Spatializer spatializer2 = (Spatializer) c0580u.f2089h.f2049n;
                                spatializer2.getClass();
                                isEnabled = AbstractC0573n.m1408c(spatializer2).isEnabled();
                                if (isEnabled) {
                                    C0575p c0575p3 = c0580u.f2089h;
                                    C4681d c4681d = c0580u.f2090i;
                                    c0575p3.getClass();
                                    boolean equals = Objects.equals(str, "audio/eac3-joc");
                                    int i9 = c4711s.f18540F;
                                    if (equals) {
                                        if (i9 == 16) {
                                            i9 = 12;
                                        }
                                    } else if (Objects.equals(str, "audio/iamf")) {
                                        if (i9 == -1) {
                                            i9 = 6;
                                        }
                                    } else if (Objects.equals(str, "audio/ac4") && (i9 == 18 || i9 == 21)) {
                                        i9 = 24;
                                    }
                                    int m9314t = AbstractC5617G.m9314t(i9);
                                    if (m9314t == 0) {
                                        canBeSpatialized = false;
                                    } else {
                                        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(m9314t);
                                        int i10 = c4711s.f18541G;
                                        if (i10 != -1) {
                                            channelMask.setSampleRate(i10);
                                        }
                                        Spatializer spatializer3 = (Spatializer) c0575p3.f2049n;
                                        spatializer3.getClass();
                                        canBeSpatialized = AbstractC0573n.m1408c(spatializer3).canBeSpatialized((AudioAttributes) c4681d.m7761b().f18262a, channelMask.build());
                                    }
                                    if (canBeSpatialized) {
                                    }
                                }
                            }
                        }
                        return false;
                }
            }
            if (Build.VERSION.SDK_INT >= 32) {
                Spatializer spatializer4 = (Spatializer) c0575p.f2049n;
                spatializer4.getClass();
                isAvailable = AbstractC0573n.m1408c(spatializer4).isAvailable();
                if (isAvailable) {
                }
            }
            return false;
        }
        return true;
    }
}
