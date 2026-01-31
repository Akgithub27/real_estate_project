import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { propertyAPI, adminAPI } from '../api/api';
import { toast } from 'react-toastify';
import { useAuth } from '../context/AuthContext';

const Dashboard = () => {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [properties, setProperties] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (user?.role === 'ADMIN') {
      fetchPendingProperties();
    } else {
      fetchUserProperties();
    }
  }, [user]);

  const fetchUserProperties = async () => {
    try {
      setLoading(true);
      const response = await propertyAPI.getUserProperties();
      setProperties(response.data);
    } catch (error) {
      toast.error('Failed to fetch properties');
    } finally {
      setLoading(false);
    }
  };

  const fetchPendingProperties = async () => {
    try {
      setLoading(true);
      const response = await adminAPI.getPendingProperties();
      setProperties(response.data.content || []);
    } catch (error) {
      toast.error('Failed to fetch pending properties');
    } finally {
      setLoading(false);
    }
  };

  const handleApprove = async (id) => {
    try {
      await adminAPI.approveProperty(id);
      toast.success('Property approved');
      fetchPendingProperties();
    } catch (error) {
      toast.error('Failed to approve property');
    }
  };

  const handleReject = async (id) => {
    try {
      await adminAPI.rejectProperty(id);
      toast.success('Property rejected');
      fetchPendingProperties();
    } catch (error) {
      toast.error('Failed to reject property');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure?')) {
      try {
        await propertyAPI.deleteProperty(id);
        toast.success('Property deleted');
        fetchUserProperties();
      } catch (error) {
        toast.error('Failed to delete property');
      }
    }
  };

  return (
    <div className="min-h-screen bg-gray-100 py-8">
      <div className="max-w-6xl mx-auto">
        <h1 className="text-3xl font-bold mb-8">
          {user?.role === 'ADMIN' ? 'Property Approvals' : 'My Properties'}
        </h1>

        {user?.role === 'CUSTOMER' && (
          <button
            onClick={() => navigate('/create-property')}
            className="mb-6 bg-blue-600 text-white px-6 py-2 rounded-lg font-bold hover:bg-blue-700"
          >
            + Create New Property
          </button>
        )}

        {loading ? (
          <p className="text-center text-gray-600">Loading...</p>
        ) : properties.length === 0 ? (
          <p className="text-center text-gray-600">No properties found</p>
        ) : (
          <div className="space-y-4">
            {properties.map((property) => (
              <div key={property.id} className="bg-white p-6 rounded-lg shadow-lg">
                <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                  <div>
                    <h3 className="text-xl font-bold">{property.title}</h3>
                    <p className="text-gray-600">{property.location}</p>
                  </div>
                  <div>
                    <p className="text-2xl font-bold text-blue-600">${property.price}</p>
                    <p className="text-sm text-gray-600">{property.type}</p>
                  </div>
                  <div>
                    <p className="font-bold">Status</p>
                    <p className={`px-3 py-1 rounded-full text-white text-sm w-fit ${
                      property.status === 'APPROVED' ? 'bg-green-500' :
                      property.status === 'REJECTED' ? 'bg-red-500' :
                      'bg-yellow-500'
                    }`}>
                      {property.status}
                    </p>
                  </div>
                  <div className="flex gap-2">
                    {user?.role === 'ADMIN' && property.status === 'PENDING' && (
                      <>
                        <button
                          onClick={() => handleApprove(property.id)}
                          className="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700"
                        >
                          Approve
                        </button>
                        <button
                          onClick={() => handleReject(property.id)}
                          className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700"
                        >
                          Reject
                        </button>
                      </>
                    )}
                    {user?.role === 'CUSTOMER' && (
                      <button
                        onClick={() => handleDelete(property.id)}
                        className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700"
                      >
                        Delete
                      </button>
                    )}
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default Dashboard;
