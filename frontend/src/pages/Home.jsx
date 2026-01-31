import React, { useState, useEffect } from 'react';
import { propertyAPI } from '../api/api';
import { toast } from 'react-toastify';

const Home = () => {
  const [properties, setProperties] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({ location: '', type: '', minPrice: '', maxPrice: '' });

  useEffect(() => {
    fetchProperties();
  }, []);

  const fetchProperties = async (searchFilters = {}) => {
    try {
      setLoading(true);
      const response = await propertyAPI.searchProperties(searchFilters);
      setProperties(response.data.content || []);
    } catch (error) {
      toast.error('Failed to fetch properties');
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = (e) => {
    e.preventDefault();
    fetchProperties(filters);
  };

  const handleFilterChange = (e) => {
    const { name, value } = e.target;
    setFilters({ ...filters, [name]: value });
  };

  return (
    <div className="min-h-screen bg-gray-50">
      {/* Header */}
      <div className="bg-blue-600 text-white py-12">
        <div className="max-w-6xl mx-auto">
          <h1 className="text-4xl font-bold mb-4">Welcome to RealNest</h1>
          <p className="text-lg">Find your perfect property today</p>
        </div>
      </div>

      {/* Search Filters */}
      <div className="max-w-6xl mx-auto py-8">
        <form onSubmit={handleSearch} className="bg-white p-6 rounded-lg shadow-lg">
          <div className="grid grid-cols-1 md:grid-cols-5 gap-4">
            <input
              type="text"
              name="location"
              placeholder="Location"
              value={filters.location}
              onChange={handleFilterChange}
              className="px-4 py-2 border rounded-lg"
            />
            <select
              name="type"
              value={filters.type}
              onChange={handleFilterChange}
              className="px-4 py-2 border rounded-lg"
            >
              <option value="">All Types</option>
              <option value="SALE">Sale</option>
              <option value="RENT">Rent</option>
            </select>
            <input
              type="number"
              name="minPrice"
              placeholder="Min Price"
              value={filters.minPrice}
              onChange={handleFilterChange}
              className="px-4 py-2 border rounded-lg"
            />
            <input
              type="number"
              name="maxPrice"
              placeholder="Max Price"
              value={filters.maxPrice}
              onChange={handleFilterChange}
              className="px-4 py-2 border rounded-lg"
            />
            <button
              type="submit"
              className="bg-blue-600 text-white px-6 py-2 rounded-lg font-bold hover:bg-blue-700"
            >
              Search
            </button>
          </div>
        </form>

        {/* Properties List */}
        <div className="mt-8">
          {loading ? (
            <p className="text-center text-gray-600">Loading properties...</p>
          ) : properties.length === 0 ? (
            <p className="text-center text-gray-600">No properties found</p>
          ) : (
            <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
              {properties.map((property) => (
                <div key={property.id} className="bg-white rounded-lg shadow-lg overflow-hidden hover:shadow-xl transition">
                  {property.imageUrl && (
                    <img src={property.imageUrl} alt={property.title} className="w-full h-48 object-cover" />
                  )}
                  <div className="p-4">
                    <h3 className="text-xl font-bold mb-2">{property.title}</h3>
                    <p className="text-gray-600 mb-2">{property.location}</p>
                    <p className="text-2xl font-bold text-blue-600 mb-2">${property.price}</p>
                    <p className="text-sm text-gray-500 mb-4">{property.description.substring(0, 100)}...</p>
                    <div className="flex justify-between items-center">
                      <span className={`px-3 py-1 rounded-full text-white text-sm ${property.type === 'SALE' ? 'bg-green-500' : 'bg-orange-500'}`}>
                        {property.type}
                      </span>
                      <a href={`/property/${property.id}`} className="text-blue-600 font-bold hover:underline">
                        View Details
                      </a>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Home;
