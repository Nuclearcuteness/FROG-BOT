package p165T2;

import java.util.Arrays;
import p172U1.AbstractC4668T;
import p172U1.C4664O;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p304j$.util.Objects;

/* renamed from: T2.a */
/* loaded from: classes3.dex */
public final class C4484a implements InterfaceC4666Q {

    /* renamed from: g */
    public static final C4711s f17364g;

    /* renamed from: h */
    public static final C4711s f17365h;

    /* renamed from: a */
    public final String f17366a;

    /* renamed from: b */
    public final String f17367b;

    /* renamed from: c */
    public final long f17368c;

    /* renamed from: d */
    public final long f17369d;

    /* renamed from: e */
    public final byte[] f17370e;

    /* renamed from: f */
    public int f17371f;

    static {
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("application/id3");
        f17364g = new C4711s(c4709r);
        C4709r c4709r2 = new C4709r();
        c4709r2.f18480m = AbstractC4668T.m7742q("application/x-scte35");
        f17365h = new C4711s(c4709r2);
    }

    public C4484a(String str, String str2, long j8, long j9, byte[] bArr) {
        this.f17366a = str;
        this.f17367b = str2;
        this.f17368c = j8;
        this.f17369d = j9;
        this.f17370e = bArr;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final /* synthetic */ void mo7207a(C4664O c4664o) {
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final C4711s mo7208b() {
        String str = this.f17366a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f17365h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f17364g;
            default:
                return null;
        }
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final byte[] mo7209c() {
        if (mo7208b() != null) {
            return this.f17370e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4484a.class == obj.getClass()) {
            C4484a c4484a = (C4484a) obj;
            if (this.f17368c == c4484a.f17368c && this.f17369d == c4484a.f17369d && Objects.equals(this.f17366a, c4484a.f17366a) && Objects.equals(this.f17367b, c4484a.f17367b) && Arrays.equals(this.f17370e, c4484a.f17370e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f17371f == 0) {
            String str = this.f17366a;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f17367b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j8 = this.f17368c;
            int i8 = (hashCode2 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f17369d;
            this.f17371f = Arrays.hashCode(this.f17370e) + ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31);
        }
        return this.f17371f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f17366a + ", id=" + this.f17369d + ", durationMs=" + this.f17368c + ", value=" + this.f17367b;
    }
}
