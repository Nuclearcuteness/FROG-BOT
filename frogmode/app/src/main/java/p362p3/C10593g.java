package p362p3;

import java.util.Collections;
import java.util.List;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p271f3.AbstractC7166j;

/* renamed from: p3.g */
/* loaded from: classes3.dex */
public final class C10593g implements InterfaceC10594h {

    /* renamed from: a */
    public final /* synthetic */ int f45049a;

    /* renamed from: b */
    public boolean f45050b;

    /* renamed from: c */
    public long f45051c;

    /* renamed from: d */
    public int f45052d;

    /* renamed from: e */
    public int f45053e;

    /* renamed from: f */
    public final Object f45054f;

    /* renamed from: g */
    public Object f45055g;

    public C10593g(List list) {
        this.f45049a = 0;
        this.f45054f = list;
        this.f45055g = new InterfaceC1724I[list.size()];
        this.f45051c = -9223372036854775807L;
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: a */
    public final void mo17108a() {
        switch (this.f45049a) {
            case 0:
                this.f45050b = false;
                this.f45051c = -9223372036854775807L;
                break;
            default:
                this.f45050b = false;
                this.f45051c = -9223372036854775807L;
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: c */
    public final void mo17109c(C5642y c5642y) {
        boolean z8;
        boolean z9;
        switch (this.f45049a) {
            case 0:
                if (this.f45050b) {
                    if (this.f45052d == 2) {
                        if (c5642y.m9410a() == 0) {
                            z9 = false;
                        } else {
                            if (c5642y.m9396B() != 32) {
                                this.f45050b = false;
                            }
                            this.f45052d--;
                            z9 = this.f45050b;
                        }
                        if (!z9) {
                        }
                    }
                    if (this.f45052d == 1) {
                        if (c5642y.m9410a() == 0) {
                            z8 = false;
                        } else {
                            if (c5642y.m9396B() != 0) {
                                this.f45050b = false;
                            }
                            this.f45052d--;
                            z8 = this.f45050b;
                        }
                        if (!z8) {
                        }
                    }
                    int i8 = c5642y.f22536b;
                    int m9410a = c5642y.m9410a();
                    for (InterfaceC1724I interfaceC1724I : (InterfaceC1724I[]) this.f45055g) {
                        c5642y.m9408N(i8);
                        interfaceC1724I.mo296d(m9410a, c5642y);
                    }
                    this.f45053e += m9410a;
                    break;
                }
                break;
            default:
                AbstractC3489c.m6427G((InterfaceC1724I) this.f45055g);
                if (this.f45050b) {
                    int m9410a2 = c5642y.m9410a();
                    int i9 = this.f45053e;
                    if (i9 < 10) {
                        int min = Math.min(m9410a2, 10 - i9);
                        byte[] bArr = c5642y.f22535a;
                        int i10 = c5642y.f22536b;
                        C5642y c5642y2 = (C5642y) this.f45054f;
                        System.arraycopy(bArr, i10, c5642y2.f22535a, this.f45053e, min);
                        if (this.f45053e + min == 10) {
                            c5642y2.m9408N(0);
                            if (73 != c5642y2.m9396B() || 68 != c5642y2.m9396B() || 51 != c5642y2.m9396B()) {
                                AbstractC5622e.m9364k("Id3Reader", "Discarding invalid ID3 tag");
                                this.f45050b = false;
                                break;
                            } else {
                                c5642y2.m9409O(3);
                                this.f45052d = c5642y2.m9395A() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(m9410a2, this.f45052d - this.f45053e);
                    ((InterfaceC1724I) this.f45055g).mo296d(min2, c5642y);
                    this.f45053e += min2;
                    break;
                }
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: d */
    public final void mo17110d(boolean z8) {
        int i8;
        switch (this.f45049a) {
            case 0:
                if (this.f45050b) {
                    AbstractC3489c.m6426F(this.f45051c != -9223372036854775807L);
                    for (InterfaceC1724I interfaceC1724I : (InterfaceC1724I[]) this.f45055g) {
                        interfaceC1724I.mo294b(this.f45051c, 1, this.f45053e, 0, null);
                    }
                    this.f45050b = false;
                    break;
                }
                break;
            default:
                AbstractC3489c.m6427G((InterfaceC1724I) this.f45055g);
                if (this.f45050b && (i8 = this.f45052d) != 0 && this.f45053e == i8) {
                    AbstractC3489c.m6426F(this.f45051c != -9223372036854775807L);
                    ((InterfaceC1724I) this.f45055g).mo294b(this.f45051c, 1, this.f45052d, 0, null);
                    this.f45050b = false;
                    break;
                }
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: e */
    public final void mo17111e(int i8, long j8) {
        switch (this.f45049a) {
            case 0:
                if ((i8 & 4) != 0) {
                    this.f45050b = true;
                    this.f45051c = j8;
                    this.f45053e = 0;
                    this.f45052d = 2;
                    break;
                }
                break;
            default:
                if ((i8 & 4) != 0) {
                    this.f45050b = true;
                    this.f45051c = j8;
                    this.f45052d = 0;
                    this.f45053e = 0;
                    break;
                }
                break;
        }
    }

    @Override // p362p3.InterfaceC10594h
    /* renamed from: f */
    public final void mo17112f(InterfaceC1745q interfaceC1745q, C10585F c10585f) {
        switch (this.f45049a) {
            case 0:
                int i8 = 0;
                while (true) {
                    InterfaceC1724I[] interfaceC1724IArr = (InterfaceC1724I[]) this.f45055g;
                    if (i8 >= interfaceC1724IArr.length) {
                        break;
                    } else {
                        C10584E c10584e = (C10584E) ((List) this.f45054f).get(i8);
                        c10585f.m17104a();
                        c10585f.m17105b();
                        InterfaceC1724I mo233B = interfaceC1745q.mo233B(c10585f.f44976d, 3);
                        C4709r c4709r = new C4709r();
                        c10585f.m17105b();
                        c4709r.f18468a = c10585f.f44977e;
                        c4709r.f18479l = AbstractC4668T.m7742q("video/mp2t");
                        c4709r.f18480m = AbstractC4668T.m7742q("application/dvbsubs");
                        c4709r.f18483p = Collections.singletonList(c10584e.f44972b);
                        c4709r.f18471d = c10584e.f44971a;
                        AbstractC7166j.m12523q(c4709r, mo233B);
                        interfaceC1724IArr[i8] = mo233B;
                        i8++;
                    }
                }
            default:
                c10585f.m17104a();
                c10585f.m17105b();
                InterfaceC1724I mo233B2 = interfaceC1745q.mo233B(c10585f.f44976d, 5);
                this.f45055g = mo233B2;
                C4709r c4709r2 = new C4709r();
                c10585f.m17105b();
                c4709r2.f18468a = c10585f.f44977e;
                c4709r2.f18479l = AbstractC4668T.m7742q("video/mp2t");
                c4709r2.f18480m = AbstractC4668T.m7742q("application/id3");
                AbstractC7166j.m12523q(c4709r2, mo233B2);
                break;
        }
    }

    public C10593g() {
        this.f45049a = 1;
        this.f45054f = new C5642y(10);
        this.f45051c = -9223372036854775807L;
    }
}
