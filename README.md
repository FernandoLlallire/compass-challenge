Stepts to run the app

`docker build -t compass-app .`

`docker run -p 8080:8080 compass-app`

Curl request example

```
curl --location 'http://localhost:8080/api/accuracy' \
--form 'file=@"/home/fernando/Downloads/Code Assessment - Find Duplicates Input - SampleCode.csv"'
```


The output is going to be in the response body, and in a file inside the container.
An example of that response is in the file `output.csv`

