package p025C7;

import java.io.IOException;
import p041E6.InterfaceC0906e;
import p091K4.C2679x7;
import p136P7.AbstractC3595q;
import p136P7.C3582d;
import p136P7.C3588j;
import p136P7.InterfaceC3573I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: C7.i */
/* loaded from: classes.dex */
public final class C0477i extends AbstractC3595q {

    /* renamed from: n */
    public final /* synthetic */ int f1695n = 1;

    /* renamed from: o */
    public boolean f1696o;

    /* renamed from: p */
    public final InterfaceC0906e f1697p;

    public C0477i(InterfaceC3573I interfaceC3573I, C2679x7 c2679x7) {
        super(interfaceC3573I);
        this.f1697p = c2679x7;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [V6.c, W6.l] */
    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f1695n) {
            case 0:
                if (!this.f1696o) {
                    try {
                        super.close();
                        break;
                    } catch (IOException e3) {
                        this.f1696o = true;
                        ((AbstractC5445l) this.f1697p).mo350c(e3);
                    }
                }
                break;
            default:
                try {
                    super.close();
                    break;
                } catch (IOException e8) {
                    this.f1696o = true;
                    ((C2679x7) this.f1697p).mo350c(e8);
                    return;
                }
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [V6.c, W6.l] */
    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I, java.io.Flushable
    public final void flush() {
        switch (this.f1695n) {
            case 0:
                if (!this.f1696o) {
                    try {
                        super.flush();
                        break;
                    } catch (IOException e3) {
                        this.f1696o = true;
                        ((AbstractC5445l) this.f1697p).mo350c(e3);
                    }
                }
                break;
            default:
                try {
                    super.flush();
                    break;
                } catch (IOException e8) {
                    this.f1696o = true;
                    ((C2679x7) this.f1697p).mo350c(e8);
                    return;
                }
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [V6.c, W6.l] */
    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I
    /* renamed from: x */
    public final void mo1208x(C3588j c3588j, long j8) {
        switch (this.f1695n) {
            case 0:
                AbstractC5444k.m9028h(c3588j, "source");
                if (this.f1696o) {
                    c3588j.m6650S(j8);
                    break;
                } else {
                    try {
                        super.mo1208x(c3588j, j8);
                        break;
                    } catch (IOException e3) {
                        this.f1696o = true;
                        ((AbstractC5445l) this.f1697p).mo350c(e3);
                        return;
                    }
                }
            default:
                if (this.f1696o) {
                    c3588j.m6650S(j8);
                    break;
                } else {
                    try {
                        super.mo1208x(c3588j, j8);
                        break;
                    } catch (IOException e8) {
                        this.f1696o = true;
                        ((C2679x7) this.f1697p).mo350c(e8);
                    }
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0477i(C3582d c3582d, InterfaceC5042c interfaceC5042c) {
        super(c3582d);
        this.f1697p = (AbstractC5445l) interfaceC5042c;
    }
}
