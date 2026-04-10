#### categories of user defined function :

#### based on arguments and return value :

no arguments , no return

void great ()

{ printf("hello!");

}



arguments ,no return

void printsum(int a,int b)

{printf("sum=%d",a+b);

}



no arguments,return value

int getnum()

{return 10;

}



argument ,return valu







# unit 4



## matrix representation



It takes row wise and column wise \\



matrrix\[3]\[3]=

{

{1,2,3},

{4,5,6},

{7,8,9}

}



### stored in memory as :

1 2 3 4 5 6 7 8 9



## string:

#### null character-'\\0'

###### In other language string as

###### string is an array of character terminated by a special character



##### char str\[]="nithish";

this line declares a character array str and initializes

it with the string



### "Hello world".

##### {'n','i','t','h','i','s','h',\\0}

 



### declaration:

###### declaring a string is as simple as declaring a one dimensional array of character type .

###### char string \_name(size)



### initialization:

##### //using character list

##### char str\[]={'n','i','t','h','i','s','h','\\0'}



### //using string litera;

#                       unit -5

## pointers:

#####         A pointer is a variable that stores the memory address of another variable . Instead

##### of holding a direct value ,  asterisk  symbol added before the pointers name (') .

### 

### Initialize the pointer :

#####            pointer initialize means assigning some address to the pointer variable .

#### what is format specifier?

#####        > think of print ()like a bank form you fill in

#####        > format specifier are placeholders in that form

#####            > they tell the computer





###    null value is \\0





##### %p memory address (pointer)

##### %o octal (base 8)number

##### %x hexadecimal(base 16)

 





##### %d-int

##### %f-float/ double

##### %c-char

##### %s-string

##### %p-pointer

##### %x%X-hexadecimal

##### %o-octal

 



### size of pointer:

#####    >on  a 32-bit system , all pointer typically occupy 4 bytes



#####    >on a 64-bit system ,all pointer typically occupy 8 bytes



### pointer arithmetic:



#####       (ptr++) -- move to the next element .

#####       (ptr--) -- move to the previous element.

 



### structures:



#####      A structure in c is a collection of variables , possibly of different types , under a single name . Each member of the structure is allocated its own memory space , and the size of the structure is the sum of the sizes of all its member .



#### union

 

 

#### structure and union accept assignment and sizeof operators

##### 

#### we use dout



#### nested structure.





## unit 5                                                                                                                 session 3

file handling in c is the process in which we create , open, read , write , and close operations on a file . c language provides different functions such as  fopen() , fwrite() , fseek(), fprint(),etc , to perform input output and many different 



&nbsp;📕 creating a new file .

&nbsp;📕 opening an existing file .

&nbsp;📕 reading from file .

&nbsp;📕 writing to a file .

&nbsp;📕 moving to a specific location in a file .

&nbsp;📕 closing a file .





syntax:

FILE \*fopen(\*file\_name , \*access\_mode);











































































