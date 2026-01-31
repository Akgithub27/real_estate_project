import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useFormik } from 'formik';
import * as Yup from 'yup';
import { propertyAPI } from '../api/api';
import { toast } from 'react-toastify';
import { useAuth } from '../context/AuthContext';

const CreateProperty = () => {
  const navigate = useNavigate();
  const { isAuthenticated } = useAuth();
  const [loading, setLoading] = useState(false);

  if (!isAuthenticated) {
    navigate('/login');
    return null;
  }

  const validationSchema = Yup.object({
    title: Yup.string().required('Title is required'),
    description: Yup.string().required('Description is required'),
    price: Yup.number().required('Price is required').positive(),
    type: Yup.string().required('Type is required'),
    location: Yup.string().required('Location is required'),
    propertyType: Yup.string().required('Property type is required'),
    bedrooms: Yup.number(),
    bathrooms: Yup.number(),
    areaSqft: Yup.number(),
  });

  const formik = useFormik({
    initialValues: {
      title: '',
      description: '',
      price: '',
      type: 'SALE',
      location: '',
      propertyType: '',
      bedrooms: '',
      bathrooms: '',
      areaSqft: '',
      amenities: '',
    },
    validationSchema,
    onSubmit: async (values) => {
      setLoading(true);
      try {
        await propertyAPI.createProperty(values);
        toast.success('Property created successfully');
        navigate('/dashboard');
      } catch (error) {
        toast.error(error.response?.data?.message || 'Failed to create property');
      } finally {
        setLoading(false);
      }
    },
  });

  return (
    <div className="min-h-screen bg-gray-100 py-8">
      <div className="max-w-2xl mx-auto bg-white p-8 rounded-lg shadow-lg">
        <h1 className="text-3xl font-bold mb-6">Create New Property</h1>
        <form onSubmit={formik.handleSubmit} className="space-y-4">
          <div>
            <label className="block text-gray-700 font-bold mb-2">Title</label>
            <input
              type="text"
              {...formik.getFieldProps('title')}
              className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
            />
            {formik.touched.title && formik.errors.title && (
              <p className="text-red-500 text-sm mt-1">{formik.errors.title}</p>
            )}
          </div>

          <div>
            <label className="block text-gray-700 font-bold mb-2">Description</label>
            <textarea
              {...formik.getFieldProps('description')}
              rows="5"
              className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
            ></textarea>
            {formik.touched.description && formik.errors.description && (
              <p className="text-red-500 text-sm mt-1">{formik.errors.description}</p>
            )}
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-gray-700 font-bold mb-2">Price</label>
              <input
                type="number"
                {...formik.getFieldProps('price')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              />
              {formik.touched.price && formik.errors.price && (
                <p className="text-red-500 text-sm mt-1">{formik.errors.price}</p>
              )}
            </div>

            <div>
              <label className="block text-gray-700 font-bold mb-2">Type</label>
              <select
                {...formik.getFieldProps('type')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              >
                <option value="SALE">Sale</option>
                <option value="RENT">Rent</option>
              </select>
            </div>
          </div>

          <div>
            <label className="block text-gray-700 font-bold mb-2">Location</label>
            <input
              type="text"
              {...formik.getFieldProps('location')}
              className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
            />
            {formik.touched.location && formik.errors.location && (
              <p className="text-red-500 text-sm mt-1">{formik.errors.location}</p>
            )}
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-gray-700 font-bold mb-2">Property Type</label>
              <select
                {...formik.getFieldProps('propertyType')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              >
                <option value="">Select</option>
                <option value="Apartment">Apartment</option>
                <option value="House">House</option>
                <option value="Land">Land</option>
                <option value="Commercial">Commercial</option>
              </select>
              {formik.touched.propertyType && formik.errors.propertyType && (
                <p className="text-red-500 text-sm mt-1">{formik.errors.propertyType}</p>
              )}
            </div>

            <div>
              <label className="block text-gray-700 font-bold mb-2">Bedrooms</label>
              <input
                type="number"
                {...formik.getFieldProps('bedrooms')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              />
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-gray-700 font-bold mb-2">Bathrooms</label>
              <input
                type="number"
                {...formik.getFieldProps('bathrooms')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              />
            </div>

            <div>
              <label className="block text-gray-700 font-bold mb-2">Area (sqft)</label>
              <input
                type="number"
                {...formik.getFieldProps('areaSqft')}
                className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
              />
            </div>
          </div>

          <div>
            <label className="block text-gray-700 font-bold mb-2">Amenities</label>
            <input
              type="text"
              {...formik.getFieldProps('amenities')}
              placeholder="e.g., Pool, Gym, Garden"
              className="w-full px-4 py-2 border rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-600"
            />
          </div>

          <button
            type="submit"
            disabled={loading}
            className="w-full bg-blue-600 text-white py-2 rounded-lg font-bold hover:bg-blue-700 disabled:bg-gray-400"
          >
            {loading ? 'Creating...' : 'Create Property'}
          </button>
        </form>
      </div>
    </div>
  );
};

export default CreateProperty;
