package p071I1;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p008B.AbstractC0203L;
import p079J1.AbstractC1900d;

/* renamed from: I1.a */
/* loaded from: classes.dex */
public final class C1688a implements InterfaceC1672J {

    /* renamed from: a */
    public final ArrayList f5954a;

    /* renamed from: b */
    public int f5955b;

    /* renamed from: c */
    public int f5956c;

    /* renamed from: d */
    public int f5957d;

    /* renamed from: e */
    public int f5958e;

    /* renamed from: f */
    public int f5959f;

    /* renamed from: g */
    public boolean f5960g;

    /* renamed from: h */
    public String f5961h;

    /* renamed from: i */
    public int f5962i;

    /* renamed from: j */
    public CharSequence f5963j;

    /* renamed from: k */
    public int f5964k;

    /* renamed from: l */
    public CharSequence f5965l;

    /* renamed from: m */
    public ArrayList f5966m;

    /* renamed from: n */
    public ArrayList f5967n;

    /* renamed from: o */
    public boolean f5968o;

    /* renamed from: p */
    public ArrayList f5969p;

    /* renamed from: q */
    public final AbstractC1675M f5970q;

    /* renamed from: r */
    public boolean f5971r;

    /* renamed from: s */
    public int f5972s;

    public C1688a(AbstractC1675M abstractC1675M) {
        abstractC1675M.m3620G();
        C1713x c1713x = abstractC1675M.f5893w;
        if (c1713x != null) {
            c1713x.f6093o.getClassLoader();
        }
        this.f5954a = new ArrayList();
        this.f5968o = false;
        this.f5972s = -1;
        this.f5970q = abstractC1675M;
    }

    @Override // p071I1.InterfaceC1672J
    /* renamed from: a */
    public final boolean mo3608a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f5960g) {
            return true;
        }
        this.f5970q.f5874d.add(this);
        return true;
    }

    /* renamed from: b */
    public final void m3706b(C1683V c1683v) {
        this.f5954a.add(c1683v);
        c1683v.f5937d = this.f5955b;
        c1683v.f5938e = this.f5956c;
        c1683v.f5939f = this.f5957d;
        c1683v.f5940g = this.f5958e;
    }

    /* renamed from: c */
    public final void m3707c(int i8) {
        if (this.f5960g) {
            if (AbstractC1675M.m3610J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i8);
            }
            ArrayList arrayList = this.f5954a;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                C1683V c1683v = (C1683V) arrayList.get(i9);
                AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = c1683v.f5935b;
                if (abstractComponentCallbacksC1710u != null) {
                    abstractComponentCallbacksC1710u.f6046E += i8;
                    if (AbstractC1675M.m3610J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c1683v.f5935b + " to " + c1683v.f5935b.f6046E);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final void m3708d() {
        ArrayList arrayList = this.f5954a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            C1683V c1683v = (C1683V) arrayList.get(size);
            if (c1683v.f5936c) {
                if (c1683v.f5934a == 8) {
                    c1683v.f5936c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i8 = c1683v.f5935b.f6052K;
                    c1683v.f5934a = 2;
                    c1683v.f5936c = false;
                    for (int i9 = size - 1; i9 >= 0; i9--) {
                        C1683V c1683v2 = (C1683V) arrayList.get(i9);
                        if (c1683v2.f5936c && c1683v2.f5935b.f6052K == i8) {
                            arrayList.remove(i9);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* renamed from: e */
    public final int m3709e(boolean z8, boolean z9) {
        if (this.f5971r) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC1675M.m3610J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C1685X());
            m3711g("  ", printWriter, true);
            printWriter.close();
        }
        this.f5971r = true;
        boolean z10 = this.f5960g;
        AbstractC1675M abstractC1675M = this.f5970q;
        if (z10) {
            this.f5972s = abstractC1675M.f5881k.getAndIncrement();
        } else {
            this.f5972s = -1;
        }
        if (z9) {
            abstractC1675M.m3664y(this, z8);
        }
        return this.f5972s;
    }

    /* renamed from: f */
    public final void m3710f(int i8, AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, String str) {
        String str2 = abstractComponentCallbacksC1710u.f6065X;
        if (str2 != null) {
            AbstractC1900d.m3936c(abstractComponentCallbacksC1710u, str2);
        }
        Class<?> cls = abstractComponentCallbacksC1710u.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = abstractComponentCallbacksC1710u.f6053L;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(abstractComponentCallbacksC1710u);
                sb.append(": was ");
                throw new IllegalStateException(AbstractC0203L.m515p(sb, abstractComponentCallbacksC1710u.f6053L, " now ", str));
            }
            abstractComponentCallbacksC1710u.f6053L = str;
        }
        if (i8 != 0) {
            if (i8 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC1710u + " with tag " + str + " to container view with no id");
            }
            int i9 = abstractComponentCallbacksC1710u.f6051J;
            if (i9 != 0 && i9 != i8) {
                throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC1710u + ": was " + abstractComponentCallbacksC1710u.f6051J + " now " + i8);
            }
            abstractComponentCallbacksC1710u.f6051J = i8;
            abstractComponentCallbacksC1710u.f6052K = i8;
        }
        m3706b(new C1683V(1, abstractComponentCallbacksC1710u));
        abstractComponentCallbacksC1710u.f6047F = this.f5970q;
    }

    /* renamed from: g */
    public final void m3711g(String str, PrintWriter printWriter, boolean z8) {
        String str2;
        if (z8) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5961h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5972s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5971r);
            if (this.f5959f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5959f));
            }
            if (this.f5955b != 0 || this.f5956c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5955b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5956c));
            }
            if (this.f5957d != 0 || this.f5958e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5957d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5958e));
            }
            if (this.f5962i != 0 || this.f5963j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5962i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5963j);
            }
            if (this.f5964k != 0 || this.f5965l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5964k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5965l);
            }
        }
        ArrayList arrayList = this.f5954a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C1683V c1683v = (C1683V) arrayList.get(i8);
            switch (c1683v.f5934a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c1683v.f5934a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i8);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c1683v.f5935b);
            if (z8) {
                if (c1683v.f5937d != 0 || c1683v.f5938e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c1683v.f5937d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c1683v.f5938e));
                }
                if (c1683v.f5939f != 0 || c1683v.f5940g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c1683v.f5939f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c1683v.f5940g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5972s >= 0) {
            sb.append(" #");
            sb.append(this.f5972s);
        }
        if (this.f5961h != null) {
            sb.append(" ");
            sb.append(this.f5961h);
        }
        sb.append("}");
        return sb.toString();
    }
}
