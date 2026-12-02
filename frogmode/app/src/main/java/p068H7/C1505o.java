package p068H7;

import java.io.IOException;
import java.util.List;
import p034D7.AbstractC0640a;

/* renamed from: H7.o */
/* loaded from: classes3.dex */
public final class C1505o extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ int f5277e = 1;

    /* renamed from: f */
    public final /* synthetic */ C1508r f5278f;

    /* renamed from: g */
    public final /* synthetic */ int f5279g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505o(String str, C1508r c1508r, int i8, List list) {
        super(str, true);
        this.f5278f = c1508r;
        this.f5279g = i8;
    }

    /* renamed from: b */
    private final long m3230b() {
        this.f5278f.f5306w.getClass();
        try {
            this.f5278f.f5293I.m3190q(this.f5279g, 9);
            synchronized (this.f5278f) {
                this.f5278f.f5295K.remove(Integer.valueOf(this.f5279g));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        switch (this.f5277e) {
            case 0:
                return m3230b();
            default:
                this.f5278f.f5306w.getClass();
                try {
                    this.f5278f.f5293I.m3190q(this.f5279g, 9);
                    synchronized (this.f5278f) {
                        this.f5278f.f5295K.remove(Integer.valueOf(this.f5279g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505o(String str, C1508r c1508r, int i8, List list, boolean z8) {
        super(str, true);
        this.f5278f = c1508r;
        this.f5279g = i8;
    }
}
