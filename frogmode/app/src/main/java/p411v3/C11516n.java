package p411v3;

import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p181V1.C4883f;
import p181V1.C4888k;

/* renamed from: v3.n */
/* loaded from: classes3.dex */
public final class C11516n {

    /* renamed from: a */
    public long f49008a;

    /* renamed from: b */
    public final C4883f f49009b;

    /* renamed from: c */
    public final C4888k f49010c;

    /* renamed from: d */
    public final /* synthetic */ C11518o f49011d;

    public C11516n(C11518o c11518o, C4883f c4883f, C4888k c4888k, long j8) {
        this.f49011d = c11518o;
        this.f49009b = c4883f;
        this.f49008a = j8;
        this.f49010c = c4888k;
    }

    /* renamed from: a */
    public final void m18783a(ByteBuffer byteBuffer, long j8) {
        AbstractC3489c.m6489z(j8 >= this.f49008a);
        byteBuffer.position((((int) (j8 - this.f49008a)) * this.f49009b.f19514d) + byteBuffer.position());
        this.f49008a = j8;
    }
}
