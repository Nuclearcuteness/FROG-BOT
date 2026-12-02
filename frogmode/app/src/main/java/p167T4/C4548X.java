package p167T4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p137Q0.C3617M;
import p153R7.AbstractC4002a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.C4272L3;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p295i0.C7735n;
import p359p0.C10548x;

/* renamed from: T4.X */
/* loaded from: classes3.dex */
public final class C4548X implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f17645m;

    /* renamed from: n */
    public final /* synthetic */ Boolean f17646n;

    /* renamed from: o */
    public final /* synthetic */ String f17647o;

    /* renamed from: p */
    public final /* synthetic */ String f17648p;

    /* renamed from: q */
    public final /* synthetic */ boolean f17649q;

    /* renamed from: r */
    public final /* synthetic */ boolean f17650r;

    public C4548X(boolean z8, Boolean bool, String str, String str2, boolean z9, boolean z10) {
        this.f17645m = z8;
        this.f17646n = bool;
        this.f17647o = str;
        this.f17648p = str2;
        this.f17649q = z9;
        this.f17650r = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0100  */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        C7735n c7735n;
        long j8;
        C4548X c4548x = this;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            if (c4548x.f17645m) {
                c5155q.m8506Y(133935756);
                AbstractC4352e2.m7457b(2, 0, 390, 24, ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a, 0L, c5155q, AbstractC6079e.m10221l(c7735n2, 16));
                c5155q = c5155q;
                c5155q.m8536q(false);
            } else {
                Boolean bool = c4548x.f17646n;
                if (bool != null) {
                    c5155q.m8506Y(1943990567);
                    String str = c4548x.f17647o;
                    if (str == null) {
                        str = bool.booleanValue() ? "Connected" : "Not connected";
                    }
                    AbstractC4582z.m7605d(str, bool.booleanValue(), null, c5155q, 0);
                    c5155q.m8536q(false);
                } else {
                    if (c4548x.f17648p != null) {
                        c5155q.m8506Y(134427013);
                        C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n;
                        C4871t c4871t = C4871t.f19470q;
                        if (c4548x.f17649q) {
                            c5155q.m8506Y(1944005659);
                            j8 = ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a;
                        } else {
                            c5155q.m8506Y(1944006361);
                            j8 = AbstractC7504j.m13023a(c5155q).f30949b;
                        }
                        c5155q.m8536q(false);
                        c7735n = c7735n2;
                        AbstractC4237E3.m7395b(c4548x.f17648p, null, j8, 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, 196608, 3072, 57306);
                        c5155q = c5155q;
                        c5155q.m8536q(false);
                    } else {
                        c7735n = c7735n2;
                        c5155q.m8506Y(134726318);
                        c5155q.m8536q(false);
                    }
                    c4548x = this;
                    if (c4548x.f17650r) {
                        AbstractC4239F0.m7398b(AbstractC4002a.m7174p(), null, AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n, 4, 0.0f, 0.0f, 0.0f, 14), 18), AbstractC7504j.m13023a(c5155q).f30949b, c5155q, 432, 0);
                    }
                }
            }
            c7735n = c7735n2;
            if (c4548x.f17650r) {
            }
        }
        return C0900B.f3255a;
    }
}
