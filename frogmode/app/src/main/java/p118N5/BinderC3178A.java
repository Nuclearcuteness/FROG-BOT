package p118N5;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p032D5.C0638a;
import p040E5.C0868D;
import p085J7.AbstractC1957d;
import p101L5.C2959a;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p134P5.AbstractC3556s;
import p134P5.C3540c;
import p134P5.C3551n;
import p220Z5.AbstractC5844b;
import p220Z5.HandlerC5847e;
import p229a6.AbstractBinderC6024a;
import p265e6.AbstractC7033b;
import p274f6.C7320a;
import p274f6.C7322c;
import p274f6.C7324e;
import p339m6.RunnableC10201z;

/* renamed from: N5.A */
/* loaded from: classes3.dex */
public final class BinderC3178A extends AbstractBinderC6024a implements InterfaceC3088g, InterfaceC3089h {

    /* renamed from: m */
    public static final C0868D f11485m = AbstractC7033b.f28351a;

    /* renamed from: f */
    public final Context f11486f;

    /* renamed from: g */
    public final HandlerC5847e f11487g;

    /* renamed from: h */
    public final C0868D f11488h;

    /* renamed from: i */
    public final Set f11489i;

    /* renamed from: j */
    public final C3540c f11490j;

    /* renamed from: k */
    public C7320a f11491k;

    /* renamed from: l */
    public C3198r f11492l;

    public BinderC3178A(Context context, HandlerC5847e handlerC5847e, C3540c c3540c) {
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f11486f = context;
        this.f11487g = handlerC5847e;
        this.f11490j = c3540c;
        this.f11489i = (Set) c3540c.f12843m;
        this.f11488h = f11485m;
    }

    @Override // p110M5.InterfaceC3089h
    /* renamed from: D0 */
    public final void mo5475D0(C2959a c2959a) {
        this.f11492l.m5601b(c2959a);
    }

    @Override // p110M5.InterfaceC3088g
    /* renamed from: W */
    public final void mo5473W(int i8) {
        C3198r c3198r = this.f11492l;
        C3196p c3196p = (C3196p) c3198r.f11555f.f11521v.get(c3198r.f11551b);
        if (c3196p != null) {
            if (c3196p.f11543m) {
                c3196p.m5598n(new C2959a(17));
            } else {
                c3196p.mo5473W(i8);
            }
        }
    }

    @Override // p110M5.InterfaceC3088g
    /* renamed from: k0 */
    public final void mo5474k0() {
        GoogleSignInAccount googleSignInAccount;
        Parcel obtain;
        Parcel obtain2;
        boolean z8 = false;
        C7320a c7320a = this.f11491k;
        c7320a.getClass();
        try {
            c7320a.f30078M.getClass();
            Account account = new Account("<<default account>>", "com.google");
            try {
                if ("<<default account>>".equals(account.name)) {
                    Context context = c7320a.f26726o;
                    ReentrantLock reentrantLock = C0638a.f2259c;
                    AbstractC3556s.m6544e(context);
                    ReentrantLock reentrantLock2 = C0638a.f2259c;
                    reentrantLock2.lock();
                    try {
                        if (C0638a.f2260d == null) {
                            C0638a.f2260d = new C0638a(context.getApplicationContext());
                        }
                        C0638a c0638a = C0638a.f2260d;
                        reentrantLock2.unlock();
                        String m1495a = c0638a.m1495a("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(m1495a)) {
                            String m1495a2 = c0638a.m1495a("googleSignInAccount:" + m1495a);
                            if (m1495a2 != null) {
                                try {
                                    googleSignInAccount = GoogleSignInAccount.m11600b(m1495a2);
                                } catch (JSONException unused) {
                                }
                                Integer num = c7320a.f30080O;
                                AbstractC3556s.m6544e(num);
                                C3551n c3551n = new C3551n(2, account, num.intValue(), googleSignInAccount);
                                C7322c c7322c = (C7322c) c7320a.m11621e();
                                obtain = Parcel.obtain();
                                obtain.writeInterfaceToken(c7322c.f23055g);
                                int i8 = AbstractC5844b.f23056a;
                                obtain.writeInt(1);
                                int m4063X = AbstractC1957d.m4063X(obtain, 20293);
                                AbstractC1957d.m4065Z(obtain, 1, 4);
                                obtain.writeInt(1);
                                AbstractC1957d.m4057R(obtain, 2, c3551n, 0);
                                AbstractC1957d.m4064Y(obtain, m4063X);
                                obtain.writeStrongBinder(this);
                                obtain2 = Parcel.obtain();
                                c7322c.f23054f.transact(12, obtain, obtain2, 0);
                                obtain2.readException();
                                obtain.recycle();
                                obtain2.recycle();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLock2.unlock();
                        throw th;
                    }
                }
                c7322c.f23054f.transact(12, obtain, obtain2, 0);
                obtain2.readException();
                obtain.recycle();
                obtain2.recycle();
                return;
            } catch (Throwable th2) {
                obtain.recycle();
                obtain2.recycle();
                throw th2;
            }
            googleSignInAccount = null;
            Integer num2 = c7320a.f30080O;
            AbstractC3556s.m6544e(num2);
            C3551n c3551n2 = new C3551n(2, account, num2.intValue(), googleSignInAccount);
            C7322c c7322c2 = (C7322c) c7320a.m11621e();
            obtain = Parcel.obtain();
            obtain.writeInterfaceToken(c7322c2.f23055g);
            int i82 = AbstractC5844b.f23056a;
            obtain.writeInt(1);
            int m4063X2 = AbstractC1957d.m4063X(obtain, 20293);
            AbstractC1957d.m4065Z(obtain, 1, 4);
            obtain.writeInt(1);
            AbstractC1957d.m4057R(obtain, 2, c3551n2, 0);
            AbstractC1957d.m4064Y(obtain, m4063X2);
            obtain.writeStrongBinder(this);
            obtain2 = Parcel.obtain();
        } catch (RemoteException e3) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f11487g.post(new RunnableC10201z(this, z8, new C7324e(1, new C2959a(8, null), null), 6));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e3);
            }
        }
    }
}
