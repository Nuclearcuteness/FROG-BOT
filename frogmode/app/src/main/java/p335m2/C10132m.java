package p335m2;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.C0039H;
import p021C3.RunnableC0450b;
import p055G2.RunnableC1237v;
import p199X1.AbstractC5617G;

/* renamed from: m2.m */
/* loaded from: classes3.dex */
public final class C10132m {

    /* renamed from: a */
    public final int f43383a;

    /* renamed from: b */
    public final C0039H f43384b;

    /* renamed from: c */
    public final CopyOnWriteArrayList f43385c;

    public C10132m(CopyOnWriteArrayList copyOnWriteArrayList, int i8, C0039H c0039h) {
        this.f43385c = copyOnWriteArrayList;
        this.f43383a = i8;
        this.f43384b = c0039h;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, m2.n] */
    /* renamed from: a */
    public final void m16248a() {
        Iterator it = this.f43385c.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            AbstractC5617G.m9285b0(c10131l.f43381a, new RunnableC10130k(this, c10131l.f43382b, 2));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, m2.n] */
    /* renamed from: b */
    public final void m16249b() {
        Iterator it = this.f43385c.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            AbstractC5617G.m9285b0(c10131l.f43381a, new RunnableC10130k(this, c10131l.f43382b, 1));
        }
    }

    /* renamed from: c */
    public final void m16250c(int i8) {
        Iterator it = this.f43385c.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            AbstractC5617G.m9285b0(c10131l.f43381a, new RunnableC0450b(this, c10131l.f43382b, i8, 4));
        }
    }

    /* renamed from: d */
    public final void m16251d(Exception exc) {
        Iterator it = this.f43385c.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            AbstractC5617G.m9285b0(c10131l.f43381a, new RunnableC1237v(this, c10131l.f43382b, exc, 14));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, m2.n] */
    /* renamed from: e */
    public final void m16252e() {
        Iterator it = this.f43385c.iterator();
        while (it.hasNext()) {
            C10131l c10131l = (C10131l) it.next();
            AbstractC5617G.m9285b0(c10131l.f43381a, new RunnableC10130k(this, c10131l.f43382b, 0));
        }
    }
}
