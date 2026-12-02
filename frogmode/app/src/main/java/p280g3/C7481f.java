package p280g3;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.UrlRequest;
import p072I2.C1726K;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p228a5.C5986h;
import p442z0.AbstractC12295c;

/* renamed from: g3.f */
/* loaded from: classes3.dex */
public final class C7481f extends AbstractC7483h {

    /* renamed from: h */
    public final C5642y f30859h = new C5642y();

    /* renamed from: i */
    public final C1726K f30860i = new C1726K();

    /* renamed from: j */
    public int f30861j = -1;

    /* renamed from: k */
    public final int f30862k;

    /* renamed from: l */
    public final C7480e[] f30863l;

    /* renamed from: m */
    public C7480e f30864m;

    /* renamed from: n */
    public List f30865n;

    /* renamed from: o */
    public List f30866o;

    /* renamed from: p */
    public C1726K f30867p;

    /* renamed from: q */
    public int f30868q;

    public C7481f(int i8, List list) {
        this.f30862k = i8 == -1 ? 1 : i8;
        if (list != null) {
            byte[] bArr = AbstractC5623f.f22470a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b8 = ((byte[]) list.get(0))[0];
            }
        }
        this.f30863l = new C7480e[8];
        for (int i9 = 0; i9 < 8; i9++) {
            this.f30863l[i9] = new C7480e();
        }
        this.f30864m = this.f30863l[0];
    }

    @Override // p280g3.AbstractC7483h, p262e2.InterfaceC6936c
    public final void flush() {
        super.flush();
        this.f30865n = null;
        this.f30866o = null;
        this.f30868q = 0;
        this.f30864m = this.f30863l[0];
        m13006m();
        this.f30867p = null;
    }

    @Override // p280g3.AbstractC7483h
    /* renamed from: g */
    public final C5986h mo12991g() {
        List list = this.f30865n;
        this.f30866o = list;
        list.getClass();
        return new C5986h(1, list);
    }

    @Override // p280g3.AbstractC7483h
    /* renamed from: h */
    public final void mo12992h(C7482g c7482g) {
        ByteBuffer byteBuffer = c7482g.f27786q;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C5642y c5642y = this.f30859h;
        c5642y.m9406L(limit, array);
        while (c5642y.m9410a() >= 3) {
            int m9396B = c5642y.m9396B();
            int i8 = m9396B & 3;
            boolean z8 = (m9396B & 4) == 4;
            byte m9396B2 = (byte) c5642y.m9396B();
            byte m9396B3 = (byte) c5642y.m9396B();
            if (i8 == 2 || i8 == 3) {
                if (z8) {
                    if (i8 == 3) {
                        m13004k();
                        int i9 = (m9396B2 & 192) >> 6;
                        int i10 = this.f30861j;
                        if (i10 != -1 && i9 != (i10 + 1) % 4) {
                            m13006m();
                            AbstractC5622e.m9364k("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f30861j + " current=" + i9);
                        }
                        this.f30861j = i9;
                        int i11 = m9396B2 & 63;
                        if (i11 == 0) {
                            i11 = 64;
                        }
                        C1726K c1726k = new C1726K(i9, i11);
                        this.f30867p = c1726k;
                        c1726k.f6139e = 1;
                        c1726k.f6136b[0] = m9396B3;
                    } else {
                        AbstractC3489c.m6489z(i8 == 2);
                        C1726K c1726k2 = this.f30867p;
                        if (c1726k2 == null) {
                            AbstractC5622e.m9357d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr = c1726k2.f6136b;
                            int i12 = c1726k2.f6139e;
                            int i13 = i12 + 1;
                            c1726k2.f6139e = i13;
                            bArr[i12] = m9396B2;
                            c1726k2.f6139e = i12 + 2;
                            bArr[i13] = m9396B3;
                        }
                    }
                    C1726K c1726k3 = this.f30867p;
                    if (c1726k3.f6139e == (c1726k3.f6138d * 2) - 1) {
                        m13004k();
                    }
                }
            }
        }
    }

    @Override // p280g3.AbstractC7483h
    /* renamed from: j */
    public final boolean mo12994j() {
        return this.f30865n != this.f30866o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: k */
    public final void m13004k() {
        C1726K c1726k = this.f30867p;
        if (c1726k == null) {
            return;
        }
        int i8 = 2;
        if (c1726k.f6139e != (c1726k.f6138d * 2) - 1) {
            AbstractC5622e.m9355b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f30867p.f6138d * 2) - 1) + ", but current index is " + this.f30867p.f6139e + " (sequence number " + this.f30867p.f6137c + ");");
        }
        C1726K c1726k2 = this.f30867p;
        byte[] bArr = c1726k2.f6136b;
        int i9 = c1726k2.f6139e;
        C1726K c1726k3 = this.f30860i;
        c1726k3.m3782o(i9, bArr);
        boolean z8 = false;
        while (true) {
            if (c1726k3.m3769b() > 0) {
                int i10 = 3;
                int m3776i = c1726k3.m3776i(3);
                int m3776i2 = c1726k3.m3776i(5);
                if (m3776i == 7) {
                    c1726k3.m3787t(i8);
                    m3776i = c1726k3.m3776i(6);
                    if (m3776i < 7) {
                        AbstractC4069E1.m7235u("Invalid extended service number: ", m3776i, "Cea708Decoder");
                    }
                }
                if (m3776i2 == 0) {
                    if (m3776i != 0) {
                        AbstractC5622e.m9364k("Cea708Decoder", "serviceNumber is non-zero (" + m3776i + ") when blockSize is 0");
                    }
                } else if (m3776i != this.f30862k) {
                    c1726k3.m3788u(m3776i2);
                } else {
                    int m3774g = (m3776i2 * 8) + c1726k3.m3774g();
                    while (c1726k3.m3774g() < m3774g) {
                        int m3776i3 = c1726k3.m3776i(8);
                        if (m3776i3 == 16) {
                            int m3776i4 = c1726k3.m3776i(8);
                            if (m3776i4 <= 31) {
                                if (m3776i4 > 7) {
                                    if (m3776i4 <= 15) {
                                        c1726k3.m3787t(8);
                                    } else if (m3776i4 <= 23) {
                                        c1726k3.m3787t(16);
                                    } else if (m3776i4 <= 31) {
                                        c1726k3.m3787t(24);
                                    }
                                }
                            } else if (m3776i4 <= 127) {
                                if (m3776i4 == 32) {
                                    this.f30864m.m12999a(' ');
                                } else if (m3776i4 == 33) {
                                    this.f30864m.m12999a((char) 160);
                                } else if (m3776i4 == 37) {
                                    this.f30864m.m12999a((char) 8230);
                                } else if (m3776i4 == 42) {
                                    this.f30864m.m12999a((char) 352);
                                } else if (m3776i4 == 44) {
                                    this.f30864m.m12999a((char) 338);
                                } else if (m3776i4 == 63) {
                                    this.f30864m.m12999a((char) 376);
                                } else if (m3776i4 == 57) {
                                    this.f30864m.m12999a((char) 8482);
                                } else if (m3776i4 == 58) {
                                    this.f30864m.m12999a((char) 353);
                                } else if (m3776i4 == 60) {
                                    this.f30864m.m12999a((char) 339);
                                } else if (m3776i4 != 61) {
                                    switch (m3776i4) {
                                        case AbstractC12295c.f51961f /* 48 */:
                                            this.f30864m.m12999a((char) 9608);
                                            break;
                                        case 49:
                                            this.f30864m.m12999a((char) 8216);
                                            break;
                                        case 50:
                                            this.f30864m.m12999a((char) 8217);
                                            break;
                                        case 51:
                                            this.f30864m.m12999a((char) 8220);
                                            break;
                                        case 52:
                                            this.f30864m.m12999a((char) 8221);
                                            break;
                                        case 53:
                                            this.f30864m.m12999a((char) 8226);
                                            break;
                                        default:
                                            switch (m3776i4) {
                                                case 118:
                                                    this.f30864m.m12999a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.f30864m.m12999a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f30864m.m12999a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f30864m.m12999a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.f30864m.m12999a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.f30864m.m12999a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f30864m.m12999a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f30864m.m12999a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f30864m.m12999a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f30864m.m12999a((char) 9484);
                                                    break;
                                                default:
                                                    AbstractC4069E1.m7235u("Invalid G2 character: ", m3776i4, "Cea708Decoder");
                                                    break;
                                            }
                                    }
                                } else {
                                    this.f30864m.m12999a((char) 8480);
                                }
                                z8 = true;
                            } else if (m3776i4 <= 159) {
                                if (m3776i4 <= 135) {
                                    c1726k3.m3787t(32);
                                } else if (m3776i4 <= 143) {
                                    c1726k3.m3787t(40);
                                } else if (m3776i4 <= 159) {
                                    c1726k3.m3787t(2);
                                    c1726k3.m3787t(c1726k3.m3776i(6) * 8);
                                }
                            } else if (m3776i4 <= 255) {
                                if (m3776i4 == 160) {
                                    this.f30864m.m12999a((char) 13252);
                                } else {
                                    AbstractC4069E1.m7235u("Invalid G3 character: ", m3776i4, "Cea708Decoder");
                                    this.f30864m.m12999a('_');
                                }
                                z8 = true;
                            } else {
                                AbstractC4069E1.m7235u("Invalid extended command: ", m3776i4, "Cea708Decoder");
                            }
                        } else if (m3776i3 <= 31) {
                            if (m3776i3 != 0) {
                                if (m3776i3 == i10) {
                                    this.f30865n = m13005l();
                                } else if (m3776i3 != 8) {
                                    switch (m3776i3) {
                                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                            m13006m();
                                            break;
                                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                            this.f30864m.m12999a('\n');
                                            break;
                                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                            break;
                                        default:
                                            if (m3776i3 < 17 || m3776i3 > 23) {
                                                if (m3776i3 < 24 || m3776i3 > 31) {
                                                    AbstractC4069E1.m7235u("Invalid C0 command: ", m3776i3, "Cea708Decoder");
                                                    break;
                                                } else {
                                                    AbstractC5622e.m9364k("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + m3776i3);
                                                    c1726k3.m3787t(16);
                                                    break;
                                                }
                                            } else {
                                                AbstractC5622e.m9364k("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + m3776i3);
                                                c1726k3.m3787t(8);
                                                break;
                                            }
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.f30864m.f30839b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (m3776i3 <= 127) {
                            if (m3776i3 == 127) {
                                this.f30864m.m12999a((char) 9835);
                            } else {
                                this.f30864m.m12999a((char) (m3776i3 & 255));
                            }
                            z8 = true;
                        } else {
                            if (m3776i3 <= 159) {
                                C7480e[] c7480eArr = this.f30863l;
                                switch (m3776i3) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        int i11 = m3776i3 - 128;
                                        if (this.f30868q != i11) {
                                            this.f30868q = i11;
                                            this.f30864m = c7480eArr[i11];
                                            break;
                                        }
                                        break;
                                    case 136:
                                        for (int i12 = 1; i12 <= 8; i12++) {
                                            if (c1726k3.m3775h()) {
                                                C7480e c7480e = c7480eArr[8 - i12];
                                                c7480e.f30838a.clear();
                                                c7480e.f30839b.clear();
                                                c7480e.f30852o = -1;
                                                c7480e.f30853p = -1;
                                                c7480e.f30854q = -1;
                                                c7480e.f30856s = -1;
                                                c7480e.f30858u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i13 = 1; i13 <= 8; i13++) {
                                            if (c1726k3.m3775h()) {
                                                c7480eArr[8 - i13].f30841d = true;
                                            }
                                        }
                                        break;
                                    case 138:
                                        for (int i14 = 1; i14 <= 8; i14++) {
                                            if (c1726k3.m3775h()) {
                                                c7480eArr[8 - i14].f30841d = false;
                                            }
                                        }
                                        break;
                                    case 139:
                                        for (int i15 = 1; i15 <= 8; i15++) {
                                            if (c1726k3.m3775h()) {
                                                c7480eArr[8 - i15].f30841d = !r3.f30841d;
                                            }
                                        }
                                        break;
                                    case 140:
                                        for (int i16 = 1; i16 <= 8; i16++) {
                                            if (c1726k3.m3775h()) {
                                                c7480eArr[8 - i16].m13001d();
                                            }
                                        }
                                        break;
                                    case 141:
                                        c1726k3.m3787t(8);
                                        break;
                                    case 142:
                                        break;
                                    case 143:
                                        m13006m();
                                        break;
                                    case 144:
                                        if (!this.f30864m.f30840c) {
                                            c1726k3.m3787t(16);
                                            i10 = 3;
                                            break;
                                        } else {
                                            c1726k3.m3776i(4);
                                            c1726k3.m3776i(2);
                                            c1726k3.m3776i(2);
                                            boolean m3775h = c1726k3.m3775h();
                                            boolean m3775h2 = c1726k3.m3775h();
                                            i10 = 3;
                                            c1726k3.m3776i(3);
                                            c1726k3.m3776i(3);
                                            this.f30864m.m13002e(m3775h, m3775h2);
                                        }
                                    case 145:
                                        if (this.f30864m.f30840c) {
                                            int m12998c = C7480e.m12998c(c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2));
                                            int m12998c2 = C7480e.m12998c(c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2));
                                            c1726k3.m3787t(2);
                                            C7480e.m12998c(c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2), 0);
                                            this.f30864m.m13003f(m12998c, m12998c2);
                                        } else {
                                            c1726k3.m3787t(24);
                                        }
                                        i10 = 3;
                                        break;
                                    case 146:
                                        if (this.f30864m.f30840c) {
                                            c1726k3.m3787t(4);
                                            int m3776i5 = c1726k3.m3776i(4);
                                            c1726k3.m3787t(2);
                                            c1726k3.m3776i(6);
                                            C7480e c7480e2 = this.f30864m;
                                            if (c7480e2.f30858u != m3776i5) {
                                                c7480e2.m12999a('\n');
                                            }
                                            c7480e2.f30858u = m3776i5;
                                        } else {
                                            c1726k3.m3787t(16);
                                        }
                                        i10 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        AbstractC4069E1.m7235u("Invalid C1 command: ", m3776i3, "Cea708Decoder");
                                        break;
                                    case 151:
                                        if (this.f30864m.f30840c) {
                                            int m12998c3 = C7480e.m12998c(c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2));
                                            c1726k3.m3776i(2);
                                            C7480e.m12998c(c1726k3.m3776i(2), c1726k3.m3776i(2), c1726k3.m3776i(2), 0);
                                            c1726k3.m3775h();
                                            c1726k3.m3775h();
                                            c1726k3.m3776i(2);
                                            c1726k3.m3776i(2);
                                            int m3776i6 = c1726k3.m3776i(2);
                                            c1726k3.m3787t(8);
                                            C7480e c7480e3 = this.f30864m;
                                            c7480e3.f30851n = m12998c3;
                                            c7480e3.f30848k = m3776i6;
                                        } else {
                                            c1726k3.m3787t(32);
                                        }
                                        i10 = 3;
                                        break;
                                    case 152:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i17 = m3776i3 - 152;
                                        C7480e c7480e4 = c7480eArr[i17];
                                        c1726k3.m3787t(i8);
                                        boolean m3775h3 = c1726k3.m3775h();
                                        c1726k3.m3787t(i8);
                                        int m3776i7 = c1726k3.m3776i(i10);
                                        boolean m3775h4 = c1726k3.m3775h();
                                        int m3776i8 = c1726k3.m3776i(7);
                                        int m3776i9 = c1726k3.m3776i(8);
                                        int m3776i10 = c1726k3.m3776i(4);
                                        int m3776i11 = c1726k3.m3776i(4);
                                        c1726k3.m3787t(i8);
                                        c1726k3.m3787t(6);
                                        c1726k3.m3787t(i8);
                                        int m3776i12 = c1726k3.m3776i(3);
                                        int m3776i13 = c1726k3.m3776i(3);
                                        c7480e4.f30840c = true;
                                        c7480e4.f30841d = m3775h3;
                                        c7480e4.f30842e = m3776i7;
                                        c7480e4.f30843f = m3775h4;
                                        c7480e4.f30844g = m3776i8;
                                        c7480e4.f30845h = m3776i9;
                                        c7480e4.f30846i = m3776i10;
                                        int i18 = m3776i11 + 1;
                                        if (c7480e4.f30847j != i18) {
                                            c7480e4.f30847j = i18;
                                            while (true) {
                                                ArrayList arrayList = c7480e4.f30838a;
                                                if (arrayList.size() >= c7480e4.f30847j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (m3776i12 != 0 && c7480e4.f30849l != m3776i12) {
                                            c7480e4.f30849l = m3776i12;
                                            int i19 = m3776i12 - 1;
                                            int i20 = C7480e.f30829B[i19];
                                            boolean z9 = C7480e.f30828A[i19];
                                            int i21 = C7480e.f30836y[i19];
                                            int i22 = C7480e.f30837z[i19];
                                            int i23 = C7480e.f30835x[i19];
                                            c7480e4.f30851n = i20;
                                            c7480e4.f30848k = i23;
                                        }
                                        if (m3776i13 != 0 && c7480e4.f30850m != m3776i13) {
                                            c7480e4.f30850m = m3776i13;
                                            int i24 = m3776i13 - 1;
                                            int i25 = C7480e.f30831D[i24];
                                            int i26 = C7480e.f30830C[i24];
                                            c7480e4.m13002e(false, false);
                                            c7480e4.m13003f(C7480e.f30833v, C7480e.f30832E[i24]);
                                        }
                                        if (this.f30868q != i17) {
                                            this.f30868q = i17;
                                            this.f30864m = c7480eArr[i17];
                                        }
                                        i10 = 3;
                                        break;
                                }
                            } else if (m3776i3 <= 255) {
                                this.f30864m.m12999a((char) (m3776i3 & 255));
                            } else {
                                AbstractC4069E1.m7235u("Invalid base command: ", m3776i3, "Cea708Decoder");
                            }
                            z8 = true;
                        }
                        i8 = 2;
                    }
                }
            }
        }
        if (z8) {
            this.f30865n = m13005l();
        }
        this.f30867p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m13005l() {
        C7479d c7479d;
        Layout.Alignment alignment;
        float f8;
        float f9;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 8; i11++) {
            C7480e[] c7480eArr = this.f30863l;
            C7480e c7480e = c7480eArr[i11];
            if (c7480e.f30840c && (!c7480e.f30838a.isEmpty() || c7480e.f30839b.length() != 0)) {
                C7480e c7480e2 = c7480eArr[i11];
                if (c7480e2.f30841d) {
                    if (c7480e2.f30840c) {
                        ArrayList arrayList2 = c7480e2.f30838a;
                        if (!arrayList2.isEmpty() || c7480e2.f30839b.length() != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                                spannableStringBuilder.append((CharSequence) arrayList2.get(i12));
                                spannableStringBuilder.append('\n');
                            }
                            spannableStringBuilder.append((CharSequence) c7480e2.m13000b());
                            int i13 = c7480e2.f30848k;
                            if (i13 != 0) {
                                if (i13 == 1) {
                                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                } else if (i13 == 2) {
                                    alignment = Layout.Alignment.ALIGN_CENTER;
                                } else if (i13 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + c7480e2.f30848k);
                                }
                                Layout.Alignment alignment2 = alignment;
                                if (c7480e2.f30843f) {
                                    f8 = c7480e2.f30845h / 209.0f;
                                    f9 = c7480e2.f30844g / 74.0f;
                                } else {
                                    f8 = c7480e2.f30845h / 99.0f;
                                    f9 = c7480e2.f30844g / 99.0f;
                                }
                                float f10 = (f8 * 0.9f) + 0.05f;
                                float f11 = (f9 * 0.9f) + 0.05f;
                                int i14 = c7480e2.f30846i;
                                i8 = i14 / 3;
                                if (i8 != 0) {
                                    i9 = i14;
                                    i10 = 0;
                                } else if (i8 == 1) {
                                    i9 = i14;
                                    i10 = 1;
                                } else {
                                    i9 = i14;
                                    i10 = 2;
                                }
                                int i15 = i9 % 3;
                                int i16 = i15 != 0 ? 0 : i15 == 1 ? 1 : 2;
                                int i17 = c7480e2.f30851n;
                                c7479d = new C7479d(spannableStringBuilder, alignment2, f11, i10, f10, i16, i17 == C7480e.f30834w, i17, c7480e2.f30842e);
                                if (c7479d != null) {
                                    arrayList.add(c7479d);
                                }
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            Layout.Alignment alignment22 = alignment;
                            if (c7480e2.f30843f) {
                            }
                            float f102 = (f8 * 0.9f) + 0.05f;
                            float f112 = (f9 * 0.9f) + 0.05f;
                            int i142 = c7480e2.f30846i;
                            i8 = i142 / 3;
                            if (i8 != 0) {
                            }
                            int i152 = i9 % 3;
                            if (i152 != 0) {
                            }
                            int i172 = c7480e2.f30851n;
                            c7479d = new C7479d(spannableStringBuilder, alignment22, f112, i10, f102, i16, i172 == C7480e.f30834w, i172, c7480e2.f30842e);
                            if (c7479d != null) {
                            }
                        }
                    }
                    c7479d = null;
                    if (c7479d != null) {
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, C7479d.f30825c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            arrayList3.add(((C7479d) arrayList.get(i18)).f30826a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    /* renamed from: m */
    public final void m13006m() {
        for (int i8 = 0; i8 < 8; i8++) {
            this.f30863l[i8].m13001d();
        }
    }
}
