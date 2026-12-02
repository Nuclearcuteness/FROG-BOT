package p225a2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: a2.e */
/* loaded from: classes3.dex */
public final class C5881e extends AbstractC5879c {

    /* renamed from: q */
    public final ContentResolver f23148q;

    /* renamed from: r */
    public Uri f23149r;

    /* renamed from: s */
    public AssetFileDescriptor f23150s;

    /* renamed from: t */
    public FileInputStream f23151t;

    /* renamed from: u */
    public long f23152u;

    /* renamed from: v */
    public boolean f23153v;

    public C5881e(Context context) {
        super(false);
        this.f23148q = context.getContentResolver();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23149r;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f23152u;
        if (j8 != 0) {
            if (j8 != -1) {
                try {
                    i9 = (int) Math.min(j8, i9);
                } catch (IOException e3) {
                    throw new C5880d(e3, 2000);
                }
            }
            FileInputStream fileInputStream = this.f23151t;
            String str = AbstractC5617G.f22445a;
            int read = fileInputStream.read(bArr, i8, i9);
            if (read != -1) {
                long j9 = this.f23152u;
                if (j9 != -1) {
                    this.f23152u = j9 - read;
                }
                m9742a(read);
                return read;
            }
        }
        return -1;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23149r = null;
        try {
            try {
                FileInputStream fileInputStream = this.f23151t;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f23151t = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23150s;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e3) {
                        throw new C5880d(e3, 2000);
                    }
                } finally {
                    this.f23150s = null;
                    if (this.f23153v) {
                        this.f23153v = false;
                        m9743b();
                    }
                }
            } catch (IOException e8) {
                throw new C5880d(e8, 2000);
            }
        } catch (Throwable th) {
            this.f23151t = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23150s;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23150s = null;
                    if (this.f23153v) {
                        this.f23153v = false;
                        m9743b();
                    }
                    throw th;
                } catch (IOException e9) {
                    throw new C5880d(e9, 2000);
                }
            } finally {
                this.f23150s = null;
                if (this.f23153v) {
                    this.f23153v = false;
                    m9743b();
                }
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            Uri normalizeScheme = c5889m.f23179a.normalizeScheme();
            this.f23149r = normalizeScheme;
            m9744c();
            boolean equals = Objects.equals(normalizeScheme.getScheme(), "content");
            ContentResolver contentResolver = this.f23148q;
            if (equals) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
            } else {
                openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, "r");
            }
            this.f23150s = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                throw new C5880d(new IOException("Could not open file descriptor for: " + normalizeScheme), 2000);
            }
            long length = openAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f23151t = fileInputStream;
            long j8 = c5889m.f23184f;
            if (length != -1 && j8 > length) {
                throw new C5880d(null, 2008);
            }
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(startOffset + j8) - startOffset;
            if (skip != j8) {
                throw new C5880d(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f23152u = -1L;
                } else {
                    long position = size - channel.position();
                    this.f23152u = position;
                    if (position < 0) {
                        throw new C5880d(null, 2008);
                    }
                }
            } else {
                long j9 = length - skip;
                this.f23152u = j9;
                if (j9 < 0) {
                    throw new C5880d(null, 2008);
                }
            }
            long j10 = c5889m.f23185g;
            if (j10 != -1) {
                long j11 = this.f23152u;
                this.f23152u = j11 == -1 ? j10 : Math.min(j11, j10);
            }
            this.f23153v = true;
            m9745d(c5889m);
            return j10 != -1 ? j10 : this.f23152u;
        } catch (C5880d e3) {
            throw e3;
        } catch (IOException e8) {
            throw new C5880d(e8, e8 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
