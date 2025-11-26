import './App.css';
import AppContent from './components/AppContent';
import Header from './components/Header';

function App() {
  return (
    <div className="App">
      <Header pageTitle="Fronted authenticated with JWT" />
        <div className='container-fluid'>
          <div className='row'>
            <div className='col'>
              <AppContent/>
            </div>
          </div>
        </div>
    </div>
  );
}

export default App;
