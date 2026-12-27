const express=require('express');const fs=require('fs');const path=require('path');
const app=express();const root=__dirname;app.disable('x-powered-by');
app.get('/health',(_,res)=>res.json({ok:true,service:'quarter-mile-updates'}));
app.get('/quarter-mile/release.json',(_,res)=>{res.set('Cache-Control','no-store');res.sendFile(path.join(root,'release.json'));});
app.use('/quarter-mile',express.static(path.join(root,'releases'),{immutable:false,maxAge:0}));
const port=process.env.PORT||10000;app.listen(port,'0.0.0.0',()=>console.log('Quarter Mile update server listening on '+port));
