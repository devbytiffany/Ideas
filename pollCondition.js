"use strict";
const pollCondition = ({ error, predicate, timeout = 100, maxRetries = 10, }) => {
    return new Promise((resolve, reject) => {
        let retries = 0;
        const pollInternal = async () => {
            try {
                const result = await predicate();
                if (result) {
                    resolve();
                    return;
                }
                retries++;
                if (retries > maxRetries) {
                    if (error)
                        reject(error);
                    else
                        resolve();
                    return;
                }
                setTimeout(pollInternal, timeout);
            }
            catch (err) {
                reject(err);
            }
        };
        pollInternal();
    });
};
async function runTests() {
    let count = 0;
    await pollCondition({
        predicate: () => {
            count++;
            console.log(`attempt ${count}`);
            return count >= 4;
        },
        timeout: 200,
    })
        .then(() => console.log("resolved!"))
        .catch((err) => console.error("rejected:", err));
    await pollCondition({
        predicate: () => false,
        timeout: 50,
        maxRetries: 3,
        error: new Error("gave up waiting"),
    })
        .then(() => console.log("resolved (no error case)"))
        .catch((err) => console.error("rejected as expected:", err.message));
}
runTests();
