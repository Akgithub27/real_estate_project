import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { propertyAPI } from '../api/api';
import { toast } from 'react-toastify';

const PropertyDetail = () => {
  const { id } = useParams();
  const [property, setProperty] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchProperty = async () => {
      try {
        setLoading(true);
        const response = await propertyAPI.getPropertyById(id);
        setProperty(response.data);
      } catch (error) {
        toast.error('Failed to fetch property details');
      } finally {
        setLoading(false);
      }
    };

    fetchProperty();
  }, [id]);

  if (loading) return <div className="text-center py-20">Loading...</div>;

  if (!property) return <div className="text-center py-20">Property not found</div>;

  return (
    <div className="min-h-screen bg-gray-100 py-8">
      <div className="max-w-4xl mx-auto bg-white rounded-lg shadow-lg overflow-hidden">
        {property.imageUrl && (
          <img src={property.imageUrl} alt={property.title} className="w-full h-96 object-cover" />
        )}
        <div className="p-8">
          <h1 className="text-4xl font-bold mb-4">{property.title}</h1>
          <p className="text-gray-600 text-lg mb-4">{property.location}</p>
          
          <div className="grid grid-cols-1 md:grid-cols-2 gap-8 mb-8">
            <div>
              <h2 className="text-3xl font-bold text-blue-600 mb-4">${property.price}</h2>
              <div className="space-y-2">
                <p><strong>Type:</strong> {property.type}</p>
                <p><strong>Property Type:</strong> {property.propertyType}</p>
                <p><strong>Bedrooms:</strong> {property.bedrooms}</p>
                <p><strong>Bathrooms:</strong> {property.bathrooms}</p>
                <p><strong>Area:</strong> {property.areaSqft} sqft</p>
                <p><strong>Status:</strong> {property.status}</p>
              </div>
            </div>
            <div>
              <h3 className="text-xl font-bold mb-4">Description</h3>
              <p className="text-gray-700 leading-relaxed">{property.description}</p>
              {property.amenities && (
                <div className="mt-4">
                  <h4 className="font-bold mb-2">Amenities</h4>
                  <p>{property.amenities}</p>
                </div>
              )}
            </div>
          </div>

          <button className="bg-blue-600 text-white px-8 py-3 rounded-lg font-bold hover:bg-blue-700">
            Contact Owner
          </button>
        </div>
      </div>
    </div>
  );
};

export default PropertyDetail;
