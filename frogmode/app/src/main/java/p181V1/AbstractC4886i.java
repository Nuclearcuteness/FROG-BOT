package p181V1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: V1.i */
/* loaded from: classes3.dex */
public abstract class AbstractC4886i implements InterfaceC4885h {

    /* renamed from: b */
    public C4883f f19517b;

    /* renamed from: c */
    public C4883f f19518c;

    /* renamed from: d */
    public C4883f f19519d;

    /* renamed from: e */
    public C4883f f19520e;

    /* renamed from: f */
    public ByteBuffer f19521f;

    /* renamed from: g */
    public ByteBuffer f19522g;

    /* renamed from: h */
    public boolean f19523h;

    public AbstractC4886i() {
        ByteBuffer byteBuffer = InterfaceC4885h.f19516a;
        this.f19521f = byteBuffer;
        this.f19522g = byteBuffer;
        C4883f c4883f = C4883f.f19510e;
        this.f19519d = c4883f;
        this.f19520e = c4883f;
        this.f19517b = c4883f;
        this.f19518c = c4883f;
    }

    /* renamed from: a */
    public abstract C4883f mo8140a(C4883f c4883f);

    @Override // p181V1.InterfaceC4885h
    /* renamed from: b */
    public boolean mo8132b() {
        return this.f19520e != C4883f.f19510e;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: c */
    public final void mo8133c() {
        ByteBuffer byteBuffer = InterfaceC4885h.f19516a;
        this.f19522g = byteBuffer;
        this.f19523h = false;
        this.f19521f = byteBuffer;
        C4883f c4883f = C4883f.f19510e;
        this.f19519d = c4883f;
        this.f19520e = c4883f;
        this.f19517b = c4883f;
        this.f19518c = c4883f;
        mo8143l();
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: d */
    public ByteBuffer mo8134d() {
        ByteBuffer byteBuffer = this.f19522g;
        this.f19522g = InterfaceC4885h.f19516a;
        return byteBuffer;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: e */
    public final void mo8135e() {
        this.f19523h = true;
        mo8142k();
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: f */
    public boolean mo8136f() {
        return this.f19523h && this.f19522g == InterfaceC4885h.f19516a;
    }

    @Override // p181V1.InterfaceC4885h
    public final void flush() {
        this.f19522g = InterfaceC4885h.f19516a;
        this.f19523h = false;
        this.f19517b = this.f19519d;
        this.f19518c = this.f19520e;
        mo8141j();
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: g */
    public final C4883f mo8137g(C4883f c4883f) {
        this.f19519d = c4883f;
        this.f19520e = mo8140a(c4883f);
        return mo8132b() ? this.f19520e : C4883f.f19510e;
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: i */
    public long mo8139i(long j8) {
        return j8;
    }

    /* renamed from: m */
    public final ByteBuffer m8144m(int i8) {
        if (this.f19521f.capacity() < i8) {
            this.f19521f = ByteBuffer.allocateDirect(i8).order(ByteOrder.nativeOrder());
        } else {
            this.f19521f.clear();
        }
        ByteBuffer byteBuffer = this.f19521f;
        this.f19522g = byteBuffer;
        return byteBuffer;
    }

    /* renamed from: j */
    public void mo8141j() {
    }

    /* renamed from: k */
    public void mo8142k() {
    }

    /* renamed from: l */
    public void mo8143l() {
    }
}
