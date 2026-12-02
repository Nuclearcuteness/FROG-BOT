package p304j$.util.concurrent;

/* renamed from: j$.util.concurrent.o */
/* loaded from: classes2.dex */
public class C8551o {

    /* renamed from: a */
    public C8547k[] f36494a;

    /* renamed from: b */
    public C8547k f36495b = null;

    /* renamed from: c */
    public C8550n f36496c;

    /* renamed from: d */
    public C8550n f36497d;

    /* renamed from: e */
    public int f36498e;

    /* renamed from: f */
    public int f36499f;

    /* renamed from: g */
    public int f36500g;

    /* renamed from: h */
    public final int f36501h;

    public C8551o(C8547k[] c8547kArr, int i8, int i9, int i10) {
        this.f36494a = c8547kArr;
        this.f36501h = i8;
        this.f36498e = i9;
        this.f36499f = i9;
        this.f36500g = i10;
    }

    /* renamed from: a */
    public final C8547k m14437a() {
        C8547k[] c8547kArr;
        int length;
        int i8;
        C8550n c8550n;
        C8547k c8547k = this.f36495b;
        if (c8547k != null) {
            c8547k = c8547k.f36489d;
        }
        while (c8547k == null) {
            if (this.f36499f >= this.f36500g || (c8547kArr = this.f36494a) == null || (length = c8547kArr.length) <= (i8 = this.f36498e) || i8 < 0) {
                this.f36495b = null;
                return null;
            }
            C8547k m14417k = ConcurrentHashMap.m14417k(c8547kArr, i8);
            if (m14417k == null || m14417k.f36486a >= 0) {
                c8547k = m14417k;
            } else if (m14417k instanceof C8543g) {
                this.f36494a = ((C8543g) m14417k).f36479e;
                C8550n c8550n2 = this.f36497d;
                if (c8550n2 == null) {
                    c8550n2 = new C8550n();
                } else {
                    this.f36497d = c8550n2.f36493d;
                }
                c8550n2.f36492c = c8547kArr;
                c8550n2.f36490a = length;
                c8550n2.f36491b = i8;
                c8550n2.f36493d = this.f36496c;
                this.f36496c = c8550n2;
                c8547k = null;
            } else {
                c8547k = m14417k instanceof C8552p ? ((C8552p) m14417k).f36505f : null;
            }
            if (this.f36496c != null) {
                while (true) {
                    c8550n = this.f36496c;
                    if (c8550n == null) {
                        break;
                    }
                    int i9 = this.f36498e;
                    int i10 = c8550n.f36490a;
                    int i11 = i9 + i10;
                    this.f36498e = i11;
                    if (i11 < length) {
                        break;
                    }
                    this.f36498e = c8550n.f36491b;
                    this.f36494a = c8550n.f36492c;
                    c8550n.f36492c = null;
                    C8550n c8550n3 = c8550n.f36493d;
                    c8550n.f36493d = this.f36497d;
                    this.f36496c = c8550n3;
                    this.f36497d = c8550n;
                    length = i10;
                }
                if (c8550n == null) {
                    int i12 = this.f36498e + this.f36501h;
                    this.f36498e = i12;
                    if (i12 >= length) {
                        int i13 = this.f36499f + 1;
                        this.f36499f = i13;
                        this.f36498e = i13;
                    }
                }
            } else {
                int i14 = i8 + this.f36501h;
                this.f36498e = i14;
                if (i14 >= length) {
                    int i15 = this.f36499f + 1;
                    this.f36499f = i15;
                    this.f36498e = i15;
                }
            }
        }
        this.f36495b = c8547k;
        return c8547k;
    }
}
