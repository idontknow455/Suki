public class Suite{static final int N=1000000;
static long[] data(){long[] v=new long[N];long x=1;for(int i=0;i<N;i++){x=(x*1103515245+12345)%2147483648L;v[i]=x>>>15;}return v;}
static long sieve(){boolean[] c=new boolean[N];long n=0;for(int i=2;i<N;i++){if(!c[i]){n++;for(long k=(long)i*i;k<N;k+=i)c[(int)k]=true;}}return n;}
static long sort(){long[] v=data();java.util.Arrays.sort(v);return v[0]+v[N/2]*3+v[N-1]*7;}
static long matmul(){long[] a=data();long s=0;for(int i=0;i<160;i++)for(int j=0;j<160;j++){long t=0;for(int k=0;k<160;k++)t+=a[i*160+k]*a[k*160+j];s+=t;}return s;}
static long fnv_hash(){long[] a=data();long h=1;for(int r=0;r<8;r++)for(int i=0;i<N;i++)h=((h^a[i])*16777619L)&0xffffffffL;return h;}
static long frame_diff(){long[] a=data();long s=0;for(int f=1;f<40;f++)for(int i=0;i<N-40;i++)s+=Math.abs(a[i+f]-a[i+f-1]);return s;}
static long box_blur(){long[] a=data();long s=0;for(int r=0;r<8;r++)for(int i=2;i<N-2;i++)s+=(a[i-2]+a[i-1]+a[i]+a[i+1]+a[i+2])/5;return s;}
static long alpha_blend(){long[] a=data();long s=0;for(int al=0;al<20;al++)for(int i=0;i<N;i++)s+=(a[i]*al+a[N-1-i]*(20-al))/20;return s;}
static long resize(){long[] a=data();long s=0;for(int r=0;r<8;r++)for(int i=0;i<N;i++){int x=i*3/4;s+=(a[x]+a[x+1])/2;}return s;}
static long histogram(){long[] a=data();long[] h=new long[256];for(int r=0;r<8;r++)for(int i=0;i<N;i++)h[(int)(a[i]&255)]++;long s=0;for(int i=0;i<256;i++)s+=h[i]*i;return s;}
static long binary_search(){long[] v=data();java.util.Arrays.sort(v);long s=0;for(int q=0;q<N;q++){long key=(q*7919L)%65536;int lo=0,hi=N;while(lo<hi){int m=(lo+hi)/2;if(v[m]<key)lo=m+1;else hi=m;}s+=lo;}return s;}
public static void main(String[] a){for(int r=0;r<5;r++){long t;long c;
t=System.nanoTime();c=sieve();System.out.println("sieve "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=sort();System.out.println("sort "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=matmul();System.out.println("matmul "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=fnv_hash();System.out.println("fnv_hash "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=frame_diff();System.out.println("frame_diff "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=box_blur();System.out.println("box_blur "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=alpha_blend();System.out.println("alpha_blend "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=resize();System.out.println("resize "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=histogram();System.out.println("histogram "+(System.nanoTime()-t)+" "+c);
t=System.nanoTime();c=binary_search();System.out.println("binary_search "+(System.nanoTime()-t)+" "+c);
}}}
