package p307j1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p233b.AbstractBinderC6278b;
import p233b.C6277a;
import p233b.InterfaceC6279c;

/* renamed from: j1.s */
/* loaded from: classes3.dex */
public final class ServiceConnectionC8907s implements Handler.Callback, ServiceConnection {

    /* renamed from: m */
    public final Context f37247m;

    /* renamed from: n */
    public final Handler f37248n;

    /* renamed from: o */
    public final HashMap f37249o = new HashMap();

    /* renamed from: p */
    public HashSet f37250p = new HashSet();

    public ServiceConnectionC8907s(Context context) {
        this.f37247m = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f37248n = new Handler(handlerThread.getLooper(), this);
    }

    /* renamed from: a */
    public final void m14852a(C8906r c8906r) {
        boolean z8;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = c8906r.f37242a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + c8906r.f37245d.size() + " queued tasks");
        }
        if (c8906r.f37245d.isEmpty()) {
            return;
        }
        if (c8906r.f37243b) {
            z8 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f37247m;
            boolean bindService = context.bindService(component, this, 33);
            c8906r.f37243b = bindService;
            if (bindService) {
                c8906r.f37246e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z8 = c8906r.f37243b;
        }
        if (!z8 || c8906r.f37244c == null) {
            m14853b(c8906r);
            return;
        }
        while (true) {
            arrayDeque = c8906r.f37245d;
            C8904p c8904p = (C8904p) arrayDeque.peek();
            if (c8904p == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + c8904p);
                }
                c8904p.m14851a(c8906r.f37244c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e3) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e3);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        m14853b(c8906r);
    }

    /* renamed from: b */
    public final void m14853b(C8906r c8906r) {
        Handler handler = this.f37248n;
        ComponentName componentName = c8906r.f37242a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i8 = c8906r.f37246e;
        int i9 = i8 + 1;
        c8906r.f37246e = i9;
        if (i9 <= 6) {
            int i10 = (1 << i8) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i10 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i10);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = c8906r.f37245d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(c8906r.f37246e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i8 = message.what;
        InterfaceC6279c interfaceC6279c = null;
        if (i8 == 0) {
            C8904p c8904p = (C8904p) message.obj;
            String string = Settings.Secure.getString(this.f37247m.getContentResolver(), "enabled_notification_listeners");
            synchronized (C8908t.f37251c) {
                if (string != null) {
                    try {
                        if (!string.equals(C8908t.f37252d)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            C8908t.f37253e = hashSet2;
                            C8908t.f37252d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = C8908t.f37253e;
            }
            if (!hashSet.equals(this.f37250p)) {
                this.f37250p = hashSet;
                List<ResolveInfo> queryIntentServices = this.f37247m.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f37249o.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f37249o.put(componentName2, new C8906r(componentName2));
                    }
                }
                Iterator it2 = this.f37249o.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        C8906r c8906r = (C8906r) entry.getValue();
                        if (c8906r.f37243b) {
                            this.f37247m.unbindService(this);
                            c8906r.f37243b = false;
                        }
                        c8906r.f37244c = null;
                        it2.remove();
                    }
                }
            }
            for (C8906r c8906r2 : this.f37249o.values()) {
                c8906r2.f37245d.add(c8904p);
                m14852a(c8906r2);
            }
        } else if (i8 == 1) {
            C8905q c8905q = (C8905q) message.obj;
            ComponentName componentName3 = c8905q.f37240a;
            IBinder iBinder = c8905q.f37241b;
            C8906r c8906r3 = (C8906r) this.f37249o.get(componentName3);
            if (c8906r3 != null) {
                int i9 = AbstractBinderC6278b.f25436e;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC6279c.f25437c);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC6279c)) {
                        C6277a c6277a = new C6277a();
                        c6277a.f25435e = iBinder;
                        interfaceC6279c = c6277a;
                    } else {
                        interfaceC6279c = (InterfaceC6279c) queryLocalInterface;
                    }
                }
                c8906r3.f37244c = interfaceC6279c;
                c8906r3.f37246e = 0;
                m14852a(c8906r3);
                return true;
            }
        } else if (i8 == 2) {
            C8906r c8906r4 = (C8906r) this.f37249o.get((ComponentName) message.obj);
            if (c8906r4 != null) {
                if (c8906r4.f37243b) {
                    this.f37247m.unbindService(this);
                    c8906r4.f37243b = false;
                }
                c8906r4.f37244c = null;
                return true;
            }
        } else {
            if (i8 != 3) {
                return false;
            }
            C8906r c8906r5 = (C8906r) this.f37249o.get((ComponentName) message.obj);
            if (c8906r5 != null) {
                m14852a(c8906r5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f37248n.obtainMessage(1, new C8905q(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f37248n.obtainMessage(2, componentName).sendToTarget();
    }
}
