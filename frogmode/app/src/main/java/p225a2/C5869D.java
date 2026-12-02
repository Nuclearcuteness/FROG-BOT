package p225a2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;

/* renamed from: a2.D */
/* loaded from: classes3.dex */
public final class C5869D extends AbstractC5879c {

    /* renamed from: q */
    public final Context f23114q;

    /* renamed from: r */
    public C5889m f23115r;

    /* renamed from: s */
    public AssetFileDescriptor f23116s;

    /* renamed from: t */
    public FileInputStream f23117t;

    /* renamed from: u */
    public long f23118u;

    /* renamed from: v */
    public boolean f23119v;

    public C5869D(Context context) {
        super(false);
        this.f23114q = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i8) {
        return Uri.parse("rawresource:///" + i8);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        C5889m c5889m = this.f23115r;
        if (c5889m != null) {
            return c5889m.f23179a;
        }
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f23118u;
        if (j8 != 0) {
            if (j8 != -1) {
                try {
                    i9 = (int) Math.min(j8, i9);
                } catch (IOException e3) {
                    throw new C5868C(null, e3, 2000);
                }
            }
            FileInputStream fileInputStream = this.f23117t;
            String str = AbstractC5617G.f22445a;
            int read = fileInputStream.read(bArr, i8, i9);
            if (read != -1) {
                long j9 = this.f23118u;
                if (j9 != -1) {
                    this.f23118u = j9 - read;
                }
                m9742a(read);
                return read;
            }
            if (this.f23118u != -1) {
                throw new C5868C("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23115r = null;
        try {
            try {
                FileInputStream fileInputStream = this.f23117t;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f23117t = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23116s;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e3) {
                        throw new C5868C(null, e3, 2000);
                    }
                } finally {
                    this.f23116s = null;
                    if (this.f23119v) {
                        this.f23119v = false;
                        m9743b();
                    }
                }
            } catch (IOException e8) {
                throw new C5868C(null, e8, 2000);
            }
        } catch (Throwable th) {
            this.f23117t = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23116s;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23116s = null;
                    if (this.f23119v) {
                        this.f23119v = false;
                        m9743b();
                    }
                    throw th;
                } catch (IOException e9) {
                    throw new C5868C(null, e9, 2000);
                }
            } finally {
                this.f23116s = null;
                if (this.f23119v) {
                    this.f23119v = false;
                    m9743b();
                }
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        Resources resourcesForApplication;
        int parseInt;
        int i8;
        Resources resources;
        this.f23115r = c5889m;
        m9744c();
        Uri normalizeScheme = c5889m.f23179a.normalizeScheme();
        boolean equals = TextUtils.equals("rawresource", normalizeScheme.getScheme());
        Context context = this.f23114q;
        if (equals) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new C5868C("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i8 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new C5868C("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new C5868C("Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e3) {
                    throw new C5868C("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e3, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    parseInt = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new C5868C("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                parseInt = resourcesForApplication.getIdentifier(AbstractC5147m.m8428G(packageName, ":", path), "raw", null);
                if (parseInt == 0) {
                    throw new C5868C("Resource not found.", null, 2005);
                }
            }
            i8 = parseInt;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i8);
            if (openRawResourceFd == null) {
                throw new C5868C("Resource is compressed: " + normalizeScheme, null, 2000);
            }
            this.f23116s = openRawResourceFd;
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f23116s.getFileDescriptor());
            this.f23117t = fileInputStream;
            long j8 = c5889m.f23184f;
            try {
                if (length != -1 && j8 > length) {
                    throw new C5868C(null, null, 2008);
                }
                long startOffset = this.f23116s.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j8) - startOffset;
                if (skip != j8) {
                    throw new C5868C(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f23118u = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f23118u = size;
                        if (size < 0) {
                            throw new C5868C(null, null, 2008);
                        }
                    }
                } else {
                    long j9 = length - skip;
                    this.f23118u = j9;
                    if (j9 < 0) {
                        throw new C5886j(2008);
                    }
                }
                long j10 = c5889m.f23185g;
                if (j10 != -1) {
                    long j11 = this.f23118u;
                    this.f23118u = j11 == -1 ? j10 : Math.min(j11, j10);
                }
                this.f23119v = true;
                m9745d(c5889m);
                return j10 != -1 ? j10 : this.f23118u;
            } catch (C5868C e8) {
                throw e8;
            } catch (IOException e9) {
                throw new C5868C(null, e9, 2000);
            }
        } catch (Resources.NotFoundException e10) {
            throw new C5868C(null, e10, 2005);
        }
    }
}
