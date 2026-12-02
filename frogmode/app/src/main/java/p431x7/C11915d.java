package p431x7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p423w7.C11863t;

/* renamed from: x7.d */
/* loaded from: classes3.dex */
public final class C11915d extends AbstractC10108l {

    /* renamed from: a */
    public final /* synthetic */ int f50366a = 1;

    /* renamed from: b */
    public final /* synthetic */ C11934w f50367b;

    /* renamed from: c */
    public final /* synthetic */ String f50368c;

    /* renamed from: d */
    public final Object f50369d;

    public C11915d(C11934w c11934w, String str) {
        this.f50367b = c11934w;
        this.f50368c = str;
        this.f50369d = c11934w.f50401b.f50144b;
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: D */
    public void mo15799D(String str) {
        switch (this.f50366a) {
            case 0:
                AbstractC5444k.m9028h(str, "value");
                this.f50367b.mo19073N(this.f50368c, new C11863t(str, false, (SerialDescriptor) this.f50369d));
                break;
            default:
                super.mo15799D(str);
                break;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: d */
    public final C2792A mo15801d() {
        switch (this.f50366a) {
            case 0:
                return this.f50367b.f50401b.f50144b;
            default:
                return (C2792A) this.f50369d;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: g */
    public void mo15804g(short s7) {
        switch (this.f50366a) {
            case 1:
                m19133y0(String.valueOf(s7 & 65535));
                break;
            default:
                super.mo15804g(s7);
                break;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: k */
    public void mo15806k(byte b8) {
        switch (this.f50366a) {
            case 1:
                m19133y0(String.valueOf(b8 & 255));
                break;
            default:
                super.mo15806k(b8);
                break;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: p */
    public void mo15809p(int i8) {
        switch (this.f50366a) {
            case 1:
                m19133y0(Long.toString(i8 & 4294967295L, 10));
                break;
            default:
                super.mo15809p(i8);
                break;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: w */
    public void mo15813w(long j8) {
        String str;
        switch (this.f50366a) {
            case 1:
                if (j8 == 0) {
                    str = "0";
                } else if (j8 > 0) {
                    str = Long.toString(j8, 10);
                } else {
                    char[] cArr = new char[64];
                    long j9 = (j8 >>> 1) / 5;
                    long j10 = 10;
                    int i8 = 63;
                    cArr[63] = Character.forDigit((int) (j8 - (j9 * j10)), 10);
                    while (j9 > 0) {
                        i8--;
                        cArr[i8] = Character.forDigit((int) (j9 % j10), 10);
                        j9 /= j10;
                    }
                    str = new String(cArr, i8, 64 - i8);
                }
                m19133y0(str);
                break;
            default:
                super.mo15813w(j8);
                break;
        }
    }

    /* renamed from: y0 */
    public void m19133y0(String str) {
        AbstractC5444k.m9028h(str, "s");
        this.f50367b.mo19073N(this.f50368c, new C11863t(str, false, null));
    }

    public C11915d(C11934w c11934w, String str, SerialDescriptor serialDescriptor) {
        this.f50367b = c11934w;
        this.f50368c = str;
        this.f50369d = serialDescriptor;
    }
}
