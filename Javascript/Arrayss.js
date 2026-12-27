num=[23,24,42,87,22]
gretestnum=num.sort()[num.length-1]
console.log(gretestnum);

//2 sum of all num
sum=0;
for(let i=0;i<num.length;i++)
{
    sum+=num[i]
}
console.log(sum)

//3]find the sum of all element but substrct  4 from element 
sum1=0
for(let i=0;i<num.length;i++)
    {
        if(!num[i]-5<5){
                sum1+=(num[i]-6)
        }
    } 
    console.log(sum1)

    //4 Crate the new array evwn no from given array
        evenarray=[]
    for(let i=0;i<num.length;i++)
    {
        if(num[i]%2==0)
        {
            evenarray.push(num[i])
        }

    }
    console.log(evenarray)


       oddarray=[]
    for(let i=0;i<num.length;i++)
    {
        if(num[i]%2!=0)
        {
            oddarray.push(num[i])
        }

    }
    console.log(oddarray)


    //checkaallno is even no if yes return true

      alleven=true
       for(let i=0;i<num.length;i++)
       {
        if(num[i]%2!=0)
        {
            alleven=false
            break
        }

       }

       console.log(alleven)


       //concat()

       arr1=[2,3,2]
       arr2=[23,3,3]
       newarr=arr1.concat(arr2)
       console.log(newarr)

       //foreach
       // all element itartion

       fruit=["apple","Mango","oranage","bluebarry"]
       fruit.forEach((elm,i)=> {
        console.log(i,elm)
        
       });

       //map
       fruit.map((v,i)=> {
        console.log(v,i)
        
       });

       //find
       //return element from array
       


       //filter()
       //return new array wuth specific condition

       evenarray=num.filter((e,i)=>e%2==0)
       console.log(evenarray)

       //find index
       //find index of banan
       indexofB=fruit.findIndex((fruit,index)=>fruit=='apple')
      console.log(indexofB)
let fruits = ["apple", "banana", "orange", "mango"];

b = fruits.find(fruit => fruit == "orange");

console.log(b);
four = num.find(v => v == 4);

console.log(four);

//result
//some()

let result = num.some(n => n % 2 == 0);

console.log(result);


//eevry


let resultt = num.every(n => n % 2 == 0);

console.log(resultt);


//reduce()


let summm = num.reduce((s, v) => s + v, 0);

console.log(summm);