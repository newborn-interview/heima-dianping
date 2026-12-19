export function goBack() {
  const returnHome = new URLSearchParams(location.search).get('returnHome') === '1'
  if (returnHome || !document.referrer || history.length <= 1) {
    location.replace('/')
  } else {
    history.back()
  }
}

export function switchLogin(event) {
  location.replace(event.currentTarget.href)
}
