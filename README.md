
## API Endpoints

### Hotels
- `GET /property-view/hotels` - Get all hotels (paginated).
- `GET /property-view/hotels/{id}` - Get detailed hotel info.
- `POST /property-view/hotels` - Create a new hotel.
- `POST /property-view/hotels/{id}/amenities` - Bulk add amenities to a hotel.
- `GET /property-view/search?city=...&brand=...` - Filtering.
- `GET /property-view/histogram/{param}` (Params: `brand`, `city`, `country`, `amenities`).

## Configuration

The application can be configured via `src/main/resources/application.properties`.

Default settings:
- **Port**: 8092
- **Database**: H2 (In-memory)


### Installation & Run
   ```bash
   git clone https://github.com/ofromm495/hotel-property-view
   cd hotel-property-view
   mvn clean spring-boot:run
