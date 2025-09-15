package DSA;

public class Triangle {
	    public static void upwardPyramid(int n) {
	        System.out.println("Upward Pyramid:");
	        for (int i = 1; i <= n; i++) {
	            for (int space = 1; space <= n - i; space++) {
	                System.out.print("  ");
	            }
	            for (int j = 1; j <= i; j++) {
	                System.out.print("N ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }

	    public static void rightNumPyr(int n) {
	    	for (int i = 1; i <=n ; i++) {
	    		for (int j = 1; j <=i; j++) {
					System.out.print(j+ " ");
				}
	    		System.out.println();
			}
	    }
	    
	
	    public static void downwardPyramid(int n) {
	        System.out.println("Downward Pyramid:");
	        for (int i = n; i >= 1; i--) {
	            for (int space = 1; space <= n - i; space++) {
	                System.out.print("  ");
	            }
	            for (int j = 1; j <= i; j++) {
	                System.out.print("N ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }

	    public static void rightPyramid(int n) {
	        System.out.println("Right-Aligned Pyramid:");
	        for (int i = 1; i <= n; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("N ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }

	    public static void leftPyramid(int n) {
	        System.out.println("Left-Aligned Pyramid:");
	        for (int i = n; i >= 1; i--) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("N ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }
	    public static void fullTriangle(int n) {
	        for (int i = 1; i <= n; i++) {
	            // Print leading spaces
	            for (int space = 1; space <= n - i; space++) {
	                System.out.print(" ");
	            }

	            // Print N's with space in between
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                System.out.print("N");
	            }

	            System.out.println();
	        }
	    }
	    
	
	   	

	    public static void patternV(int n) {
	        for (int row = 1; row <= 2 * n; row++) {
	            int rowChange = row > n ? 2 * n - (row - 1) : row;
	            for (int col = 1; col <= 2 * n; col++) {
	                if (col <= n - rowChange + 1 || col > n + rowChange - 1) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }
	            System.out.println();
	        }
	    }
	    
	    
   public static void PatternA(int n) {
	    	
	    	for(int i= 1; i<=n; i++) {
	    		int p = (i%2==0)?0:1;
	    		for(int j = 1; j<=i;j++) {
	    			System.out.print(p+ " ");
	    			p= 1-p;
	    			
	    		}
	    		System.out.println();
	    	}
	    }
	   public static void PatternB(int n) {
	   	
	   	int p =1;
	   	for (int i = 1; i <= n; i++) {
				for (int j = 1; j <=i ; j++) {
					System.out.print(p++ + " ");
				}
				System.out.println();
			}
	   }
	   
	   public static void PatternC(int n) {
	    	
	    	for(int i=1; i<=n; i++) {
	    		for(int j =1; j<=n-(i-1);j++) {
	    			System.out.print(i+ " ");
	    		}
	    		System.out.println();
	    	}
	    }
	   
	   
		 public static void PatternD(int n) {
				   
				   for(int row = 1; row <= n*2; row++) {
					   
					   int Changerow = row > n ? (n*2)-row:row;
					   
					   for(int col =1; col<=Changerow; col++) {
						   System.out.print("* ");
					   }
					   System.out.println();
				   }
			   }
		 
			public static void PatternF(int n) {
		   		for(int row =1; row<=n; row++) {
		   			for(int space =1; space<= (n-row); space++) {
			   			System.out.print("  ");
			   		}for(int star =1; star<=row;star++) {
			   			System.out.print("* ");
			   		}
			   		System.out.println();
		   		}
		   		
		   	}
			
			 
			   
			  
			   
		   	public static void PatternG(int n) {
		   		
		   		for(int row =1; row <= n; row++) {
		   			
		   			for(int sp=1; sp<=(row-1);sp++) {
		   				System.out.print(" ");
		   			}for(int st =1; st<= n-(row-1); st++) {
		   				System.out.print("*");
		   			}
		   			System.out.println();
		   		}
		   	}
		   	
		   	public static void PatternH(int n) {
		   		
		   		for(int row =1; row <= n; row++) {
		   			for(int space =1; space <= (n- row); space++) {
		   				System.out.print(" ");
		   			}for(int st =1; st <= (row*2)-1; st++) {
		   				System.out.print("*");
		   			}System.out.println();
		   		}
		   	}
			
		   	public static void PatternJ(int n) {
		   		for(int i=1; i<=n; i++) {
		   			for(int sp=1; sp<=(n-i);sp++) {
		   				System.out.print("  ");
		   			}for(int st=1; st<=(i*2)-1;st++) {
		   				if(st==1 || st == (i*2)-1 || i==n) {
		   					System.out.print("* ");
		   				}else {
		   					System.out.print("  ");
		   				}
		   			}System.out.println();
		   		}
		   	}
	    
	    public static void main(String[] args) {
	        int n = 5;
//
//	        downwardPyramid(n);
//	        fullTriangle(n);
//	        leftPyramid(n);
//	        rightPyramid(n);
//	        PatternA(n);
//	        PatternB(n);
//	        upwardPyramid(n);
//	        PatternC(n);
//	        PatternD(n);
//	       PatternF(n);
//	        PatternG(n);
//	        PatternH(n);
	        PatternJ(n);
//	        patternV(n);
	    }
	    
	    

}
