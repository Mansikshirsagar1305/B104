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
      
    