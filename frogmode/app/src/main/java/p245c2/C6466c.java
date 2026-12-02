package p245c2;

import java.util.Map;
import org.chromium.net.CronetEngine;
import p225a2.InterfaceC5898v;
import p225a2.InterfaceC5902z;
import p247c4.C6494c;
import p367q.ExecutorC10653a;

/* renamed from: c2.c */
/* loaded from: classes3.dex */
public final class C6466c implements InterfaceC5898v {

    /* renamed from: m */
    public final CronetEngine f26012m;

    /* renamed from: n */
    public final ExecutorC10653a f26013n;

    /* renamed from: o */
    public final C6494c f26014o = new C6494c();

    /* renamed from: p */
    public final int f26015p = 3;

    /* renamed from: q */
    public final int f26016q = 8000;

    /* renamed from: r */
    public final int f26017r = 8000;

    /* renamed from: s */
    public final int f26018s = 32768;

    public C6466c(CronetEngine cronetEngine, ExecutorC10653a executorC10653a) {
        this.f26012m = cronetEngine;
        this.f26013n = executorC10653a;
    }

    @Override // p225a2.InterfaceC5898v
    /* renamed from: i */
    public final InterfaceC5898v mo6016i(Map map) {
        this.f26014o.m11313a(map);
        return this;
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public final InterfaceC5902z mo254d() {
        return new C6469f(this.f26012m, this.f26013n, this.f26015p, this.f26016q, this.f26017r, this.f26014o, this.f26018s);
    }
}
